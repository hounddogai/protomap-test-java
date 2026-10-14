package com.acme.finance.revrec.contract.segment;

public final class TieredContractCycles {
    private TieredContractCycles() {}

    /** Starts a tiered contract cycle in status open. */
    public static TieredContractCycle newTieredContractCycle(String code, String label) {
        return new TieredContractCycle(code, label, "", "", false, "", "", 0.0, TieredContractCycleStatus.OPEN);
    }
}
