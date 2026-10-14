package com.acme.finance.revrec.contract.rollup;

public final class ContractTemplates {
    private ContractTemplates() {}

    /** Starts a contract template in status open. */
    public static ContractTemplate newContractTemplate(String code, String label) {
        return new ContractTemplate(code, label, 0.0, "", "", ContractTemplateStatus.OPEN);
    }
}
