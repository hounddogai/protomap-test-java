package com.acme.finance.revrec.standaloneprice.ledger;

public final class StandalonePriceLedgers {
    private StandalonePriceLedgers() {}

    /** Starts a standalone price ledger in status proposed. */
    public static StandalonePriceLedger newStandalonePriceLedger(String code, String name) {
        return new StandalonePriceLedger(code, name, "", 0, 0.0, StandalonePriceLedgerStatus.PROPOSED);
    }
}
