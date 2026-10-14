package com.acme.finance.investor.capitalcall.agreement;

public final class ManualCapitalCallMappings {
    private ManualCapitalCallMappings() {}

    /** Starts a manual capital call mapping in status planned. */
    public static ManualCapitalCallMapping newManualCapitalCallMapping(String code, String label) {
        return new ManualCapitalCallMapping(code, label, false, 0, "", "", ManualCapitalCallMappingStatus.PLANNED);
    }
}
