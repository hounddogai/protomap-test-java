package com.acme.finance.revrec.contract.profile;

public final class GlobalContractQuotas {
    private GlobalContractQuotas() {}

    /** Starts a global contract quota in status requested. */
    public static GlobalContractQuota newGlobalContractQuota(String code, String label) {
        return new GlobalContractQuota(code, label, false, "", 0, 0, "", "", GlobalContractQuotaStatus.REQUESTED);
    }
}
