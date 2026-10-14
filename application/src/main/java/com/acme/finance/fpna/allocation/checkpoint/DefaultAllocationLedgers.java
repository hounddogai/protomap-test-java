package com.acme.finance.fpna.allocation.checkpoint;

public final class DefaultAllocationLedgers {
    private DefaultAllocationLedgers() {}

    /** Starts a default allocation ledger in status open. */
    public static DefaultAllocationLedger newDefaultAllocationLedger(String code, String label) {
        return new DefaultAllocationLedger(
                code,
                label,
                0.0,
                "",
                0.0,
                "",
                "",
                0,
                0,
                0.0,
                0.0,
                DefaultAllocationLedgerStatus.OPEN);
    }
}
