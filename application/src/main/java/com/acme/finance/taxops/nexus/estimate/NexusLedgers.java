package com.acme.finance.taxops.nexus.estimate;

public final class NexusLedgers {
    private NexusLedgers() {}

    /** Starts a nexus ledger in status planned. */
    public static NexusLedger newNexusLedger(String code, String title) {
        return new NexusLedger(code, title, 0, 0.0, 0.0, 0.0, "", NexusLedgerStatus.PLANNED);
    }
}
