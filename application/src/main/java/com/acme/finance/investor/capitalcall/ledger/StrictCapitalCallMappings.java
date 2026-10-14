package com.acme.finance.investor.capitalcall.ledger;

public final class StrictCapitalCallMappings {
    private StrictCapitalCallMappings() {}

    /** Starts a strict capital call mapping in status planned. */
    public static StrictCapitalCallMapping newStrictCapitalCallMapping(String code, String label) {
        return new StrictCapitalCallMapping(code, label, "", "", 0, "", StrictCapitalCallMappingStatus.PLANNED);
    }
}
