package com.acme.finance.taxops.withholding.ledger;

public final class WithholdingEntries {
    private WithholdingEntries() {}

    /** Starts a withholding entry in status requested. */
    public static WithholdingEntry newWithholdingEntry(String code, String label) {
        return new WithholdingEntry(code, label, 0, 0, 0, false, "", 0.0, WithholdingEntryStatus.REQUESTED);
    }
}
