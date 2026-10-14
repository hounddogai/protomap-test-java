package com.acme.finance.revrec.contract.baseline;

public final class PrimaryContractCycles {
    private PrimaryContractCycles() {}

    /** Starts a primary contract cycle in status draft. */
    public static PrimaryContractCycle newPrimaryContractCycle(String code, String title) {
        return new PrimaryContractCycle(code, title, "", 0.0, "", "", "", false, 0, PrimaryContractCycleStatus.DRAFT);
    }
}
