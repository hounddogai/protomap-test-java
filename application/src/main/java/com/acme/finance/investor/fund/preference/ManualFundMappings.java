package com.acme.finance.investor.fund.preference;

public final class ManualFundMappings {
    private ManualFundMappings() {}

    /** Starts a manual fund mapping in status created. */
    public static ManualFundMapping newManualFundMapping(String code, String label) {
        return new ManualFundMapping(code, label, "", 0.0, "", false, "", "", ManualFundMappingStatus.CREATED);
    }
}
