package com.acme.finance.revrec.contract.agreement;

public final class ContractAgreements {
    private ContractAgreements() {}

    /** Starts a contract agreement in status idle. */
    public static ContractAgreement newContractAgreement(String code, String name) {
        return new ContractAgreement(code, name, "", "", "", "", 0, 0, ContractAgreementStatus.IDLE);
    }
}
