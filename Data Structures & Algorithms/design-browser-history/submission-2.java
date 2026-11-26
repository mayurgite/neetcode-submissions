class BrowserHistory {
    private ArrayList<String> browser = new ArrayList<>();
    private String homepage;
    private int counter = 0;

    public BrowserHistory(String homepage) {
        browser.add(homepage);
        counter++;
    }

    public void visit(String url) {
        while (browser.size() > counter) {
            browser.remove(browser.size() - 1);
        }
        browser.add(url);
        counter++;
    }

    public String back(int steps) {
        counter = Math.max(1, counter - steps);
        return browser.get(counter - 1);
    }

    public String forward(int steps) {
        counter = Math.min(browser.size(), counter + steps);
        return browser.get(counter - 1);
    }
}