package com.acme.finance.revrec.contract.quota;

public final class TieredContractQuotas {
    private TieredContractQuotas() {}

    /** Starts a tiered contract quota in status requested. */
    public static TieredContractQuota newTieredContractQuota(String code, String label) {
        return new TieredContractQuota(code, label, 0, "", 0.0, 0.0, TieredContractQuotaStatus.REQUESTED);
    }
}
