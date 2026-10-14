package com.acme.finance.revrec.contract.cycle;

public final class ContractCycles {
    private ContractCycles() {}

    /** Starts a contract cycle in status idle. */
    public static ContractCycle newContractCycle(String code, String label) {
        return new ContractCycle(code, label, 0, false, 0, 0, 0.0, 0.0, 0, ContractCycleStatus.IDLE);
    }
}
