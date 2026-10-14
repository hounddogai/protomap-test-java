package com.acme.finance.credit.covenant.mapping;

public final class CovenantMappings {
    private CovenantMappings() {}

    /** Starts a covenant mapping in status new. */
    public static CovenantMapping newCovenantMapping(String code, String title) {
        return new CovenantMapping(code, title, false, "", "", 0.0, 0.0, CovenantMappingStatus.NEW);
    }
}
