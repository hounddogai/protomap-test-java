package com.acme.finance.fpna.driver.window;

public final class StrictDriverWindows {
    private StrictDriverWindows() {}

    /** Starts a strict driver window in status new. */
    public static StrictDriverWindow newStrictDriverWindow(String code, String title) {
        return new StrictDriverWindow(code, title, 0.0, 0, 0, 0, 0.0, 0.0, StrictDriverWindowStatus.NEW);
    }
}
