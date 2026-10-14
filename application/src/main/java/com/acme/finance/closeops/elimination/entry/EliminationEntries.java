package com.acme.finance.closeops.elimination.entry;

public final class EliminationEntries {
    private EliminationEntries() {}

    /** Starts a elimination entry in status requested. */
    public static EliminationEntry newEliminationEntry(String code, String name) {
        return new EliminationEntry(code, name, 0.0, 0.0, "", EliminationEntryStatus.REQUESTED);
    }
}
