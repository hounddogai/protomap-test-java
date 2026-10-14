package com.acme.finance.investor.capitalcall.template;

public final class GlobalCapitalCallMappings {
    private GlobalCapitalCallMappings() {}

    /** Starts a global capital call mapping in status open. */
    public static GlobalCapitalCallMapping newGlobalCapitalCallMapping(String code, String title) {
        return new GlobalCapitalCallMapping(code, title, 0, 0, "", "", 0, 0.0, 0, GlobalCapitalCallMappingStatus.OPEN);
    }
}
