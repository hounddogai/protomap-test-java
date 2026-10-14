package com.acme.finance.investor.capitalcall.tier;

public final class CapitalCallMappings {
    private CapitalCallMappings() {}

    /** Starts a capital call mapping in status new. */
    public static CapitalCallMapping newCapitalCallMapping(String code, String title) {
        return new CapitalCallMapping(code, title, 0.0, 0.0, false, 0, false, 0.0, 0, CapitalCallMappingStatus.NEW);
    }
}
