package com.acme.finance.revrec.contract.contractagreement;

public final class RollingContractAgreements {
    private RollingContractAgreements() {}

    /** Starts a rolling contract agreement in status created. */
    public static RollingContractAgreement newRollingContractAgreement(String code, String label) {
        return new RollingContractAgreement(code, label, 0, "", 0, 0.0, "", "", RollingContractAgreementStatus.CREATED);
    }
}
