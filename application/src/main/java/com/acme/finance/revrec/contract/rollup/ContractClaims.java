package com.acme.finance.revrec.contract.rollup;

public final class ContractClaims {
    private ContractClaims() {}

    /** Starts a contract claim in status idle. */
    public static ContractClaim newContractClaim(String code, String title) {
        return new ContractClaim(code, title, 0.0, "", 0, ContractClaimStatus.IDLE);
    }
}
