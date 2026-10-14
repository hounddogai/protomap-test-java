package com.acme.finance.leasing.rightofuse.metric;

public final class RightOfUseBundles {
    private RightOfUseBundles() {}

    /** Starts a right of use bundle in status idle. */
    public static RightOfUseBundle newRightOfUseBundle(String code, String name) {
        return new RightOfUseBundle(code, name, false, 0, 0.0, false, 0, 0, RightOfUseBundleStatus.IDLE);
    }
}
