package com.acme.finance.revrec.contract.recorditem;

public final class ContractQuotas {
    private ContractQuotas() {}

    /** Starts a contract quota in status planned. */
    public static ContractQuota newContractQuota(String code, String name) {
        return new ContractQuota(code, name, 0, 0.0, false, 0.0, ContractQuotaStatus.PLANNED);
    }
}
