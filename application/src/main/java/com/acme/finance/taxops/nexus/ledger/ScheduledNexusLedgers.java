package com.acme.finance.taxops.nexus.ledger;

public final class ScheduledNexusLedgers {
    private ScheduledNexusLedgers() {}

    /** Starts a scheduled nexus ledger in status created. */
    public static ScheduledNexusLedger newScheduledNexusLedger(String code, String label) {
        return new ScheduledNexusLedger(
                code,
                label,
                0.0,
                0,
                0.0,
                "",
                "",
                0,
                0.0,
                0.0,
                "",
                ScheduledNexusLedgerStatus.CREATED);
    }
}
