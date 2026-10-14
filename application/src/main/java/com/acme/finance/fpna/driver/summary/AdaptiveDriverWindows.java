package com.acme.finance.fpna.driver.summary;

public final class AdaptiveDriverWindows {
    private AdaptiveDriverWindows() {}

    /** Starts a adaptive driver window in status open. */
    public static AdaptiveDriverWindow newAdaptiveDriverWindow(String code, String label) {
        return new AdaptiveDriverWindow(code, label, "", "", "", 0.0, 0, 0.0, AdaptiveDriverWindowStatus.OPEN);
    }
}
