package com.acme.finance.revrec.contract.ledger;

public final class PrimaryContractRequests {
    private PrimaryContractRequests() {}

    /** Starts a primary contract request in status idle. */
    public static PrimaryContractRequest newPrimaryContractRequest(String code, String name) {
        return new PrimaryContractRequest(code, name, "", "", 0.0, PrimaryContractRequestStatus.IDLE);
    }
}
