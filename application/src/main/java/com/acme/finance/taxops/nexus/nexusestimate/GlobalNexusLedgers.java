package com.acme.finance.taxops.nexus.nexusestimate;

public final class GlobalNexusLedgers {
    private GlobalNexusLedgers() {}

    /** Starts a global nexus ledger in status new. */
    public static GlobalNexusLedger newGlobalNexusLedger(String code, String title) {
        return new GlobalNexusLedger(code, title, "", "", 0, 0, "", false, GlobalNexusLedgerStatus.NEW);
    }
}
