package com.acme.finance.regreport.statutoryreturn.assignment;

public final class StatutoryReturnMappings {
    private StatutoryReturnMappings() {}

    /** Starts a statutory return mapping in status idle. */
    public static StatutoryReturnMapping newStatutoryReturnMapping(String code, String label) {
        return new StatutoryReturnMapping(code, label, 0.0, 0.0, 0.0, "", false, StatutoryReturnMappingStatus.IDLE);
    }
}
