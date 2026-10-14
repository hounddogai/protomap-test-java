package com.acme.finance.revrec.contract.variance;

public final class ContractCheckpoints {
    private ContractCheckpoints() {}

    /** Starts a contract checkpoint in status planned. */
    public static ContractCheckpoint newContractCheckpoint(String code, String label) {
        return new ContractCheckpoint(code, label, 0, "", 0, 0.0, "", ContractCheckpointStatus.PLANNED);
    }
}
