public class MessageBuilder
{
    private String message;
    private int numWords;

    public MessageBuilder(String startingWord)
    {
        message = startingWord;
        numWords = 1;
        String precedingWord = startingWord;
        String nextWord = getNextWord(precedingWord);
        if(startingWord != null)
        {
            while (nextWord != null) {
                numWords++;
                message += " " + nextWord;
                precedingWord = nextWord;
                nextWord = getNextWord(precedingWord);
            }
        }
    }

    public String getMessage()
    {
        return message;
    }

    public int getNumWords()
    {
        return numWords;
    }

    public String getNextWord(String s) {
        // CODE FOR THIS METHOD WAS NOT SHOWN IN FRQ, BUT IT WAS ADDED HERE TO ENABLE TESTING
        String[] tests = {"The", "book", "on", "the", "table", null, "good", "morning", "sunshine", null, "a", "b", "c", "d", "e", "f", "g", "h", null, "nice", "job", null, "yikes", null, "As", "soon", "as", "possible", null};
        for (int i = 0; i < tests.length; i++) {
            if (tests[i] != null) {
                if (tests[i].equals(s)) {
                    return tests[i + 1];
                }
            }
        }
        return null;
    }


    public String getAbbreviation()
    {
        String abbreviation = message.substring(0,1);
        for (int i = 0; i < message.length() - 1; i++)
        {
            if (message.substring(i , i + 1).equals(" "))
            {
                abbreviation += message.substring (i + 1, i + 2);
            }
        }
        return abbreviation;
    }
}

