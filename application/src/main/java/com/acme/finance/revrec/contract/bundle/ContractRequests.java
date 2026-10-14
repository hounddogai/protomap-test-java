package com.acme.finance.revrec.contract.bundle;

public final class ContractRequests {
    private ContractRequests() {}

    /** Starts a contract request in status draft. */
    public static ContractRequest newContractRequest(String code, String label) {
        return new ContractRequest(code, label, false, "", "", 0, "", 0.0, ContractRequestStatus.DRAFT);
    }
}
