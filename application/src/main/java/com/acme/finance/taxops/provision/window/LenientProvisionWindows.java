package com.acme.finance.taxops.provision.window;

public final class LenientProvisionWindows {
    private LenientProvisionWindows() {}

    /** Starts a lenient provision window in status draft. */
    public static LenientProvisionWindow newLenientProvisionWindow(String code, String name) {
        return new LenientProvisionWindow(
                code,
                name,
                0,
                false,
                0.0,
                "",
                "",
                "",
                "",
                0.0,
                0.0,
                LenientProvisionWindowStatus.DRAFT);
    }
}
