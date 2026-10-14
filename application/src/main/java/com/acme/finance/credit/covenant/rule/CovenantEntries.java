package com.acme.finance.credit.covenant.rule;

public final class CovenantEntries {
    private CovenantEntries() {}

    /** Starts a covenant entry in status created. */
    public static CovenantEntry newCovenantEntry(String code, String label) {
        return new CovenantEntry(code, label, "", 0.0, 0, CovenantEntryStatus.CREATED);
    }
}
