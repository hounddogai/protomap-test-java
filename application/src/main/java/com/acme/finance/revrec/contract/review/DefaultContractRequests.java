package com.acme.finance.revrec.contract.review;

public final class DefaultContractRequests {
    private DefaultContractRequests() {}

    /** Starts a default contract request in status open. */
    public static DefaultContractRequest newDefaultContractRequest(String code, String label) {
        return new DefaultContractRequest(code, label, 0.0, "", "", DefaultContractRequestStatus.OPEN);
    }
}
