package com.acme.finance.investor.capitalcall.manifest;

public final class CapitalCallTargets {
    private CapitalCallTargets() {}

    /** Starts a capital call target in status new. */
    public static CapitalCallTarget newCapitalCallTarget(String code, String name) {
        return new CapitalCallTarget(code, name, 0.0, "", "", 0.0, 0, "", 0.0, 0, "", CapitalCallTargetStatus.NEW);
    }
}
