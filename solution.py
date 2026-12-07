class Solution:
    def numDifferentIntegers(self, word: str) -> int:
        s = re.split(r'[qwertyuiopasdfghjklzxcvbnm]', word)
        st = set()
        for n in s:
            if n != '':
                st.add(int(n))

        return len(st)
