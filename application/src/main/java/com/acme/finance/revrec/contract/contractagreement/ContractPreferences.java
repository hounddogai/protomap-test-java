package com.acme.finance.revrec.contract.contractagreement;

public final class ContractPreferences {
    private ContractPreferences() {}

    /** Starts a contract preference in status created. */
    public static ContractPreference newContractPreference(String code, String title) {
        return new ContractPreference(code, title, "", "", 0, ContractPreferenceStatus.CREATED);
    }
}
