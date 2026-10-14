package com.acme.finance.closeops.elimination.audit;

public final class EliminationGroups {
    private EliminationGroups() {}

    /** Starts a elimination group in status idle. */
    public static EliminationGroup newEliminationGroup(String code, String label) {
        return new EliminationGroup(code, label, "", "", 0.0, 0.0, 0, 0.0, "", EliminationGroupStatus.IDLE);
    }
}
