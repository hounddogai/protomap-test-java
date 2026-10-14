package com.acme.finance.closeops.elimination.policy;

public final class EliminationRequests {
    private EliminationRequests() {}

    /** Starts a elimination request in status created. */
    public static EliminationRequest newEliminationRequest(String code, String label) {
        return new EliminationRequest(code, label, false, 0, 0, "", EliminationRequestStatus.CREATED);
    }
}
