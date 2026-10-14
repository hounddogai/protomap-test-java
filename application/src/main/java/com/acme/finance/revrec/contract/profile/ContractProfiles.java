package com.acme.finance.revrec.contract.profile;

public final class ContractProfiles {
    private ContractProfiles() {}

    /** Starts a contract profile in status requested. */
    public static ContractProfile newContractProfile(String code, String title) {
        return new ContractProfile(code, title, 0.0, 0.0, 0.0, 0, 0, "", 0.0, "", ContractProfileStatus.REQUESTED);
    }
}
