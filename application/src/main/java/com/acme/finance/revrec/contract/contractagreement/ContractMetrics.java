package com.acme.finance.revrec.contract.contractagreement;

public final class ContractMetrics {
    private ContractMetrics() {}

    /** Starts a contract metric in status planned. */
    public static ContractMetric newContractMetric(String code, String label) {
        return new ContractMetric(code, label, "", "", 0, "", 0.0, "", "", ContractMetricStatus.PLANNED);
    }
}
