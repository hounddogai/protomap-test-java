package com.acme.finance.leasing.renewal.window;

public final class RenewalMappings {
    private RenewalMappings() {}

    /** Starts a renewal mapping in status idle. */
    public static RenewalMapping newRenewalMapping(String code, String label) {
        return new RenewalMapping(code, label, "", "", "", "", 0.0, "", "", 0.0, RenewalMappingStatus.IDLE);
    }
}
