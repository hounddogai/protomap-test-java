package com.acme.finance.credit.covenant.mapping;

public final class CovenantRequests {
    private CovenantRequests() {}

    /** Starts a covenant request in status created. */
    public static CovenantRequest newCovenantRequest(String code, String label) {
        return new CovenantRequest(code, label, false, 0, "", "", "", "", CovenantRequestStatus.CREATED);
    }
}
