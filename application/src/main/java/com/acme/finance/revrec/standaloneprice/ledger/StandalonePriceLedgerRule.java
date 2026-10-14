package com.acme.finance.revrec.standaloneprice.ledger;

import java.util.List;

/** A rule a standalone price ledger must pass. Check returns its problems, or none. */
public interface StandalonePriceLedgerRule {
    List<String> check(StandalonePriceLedger item);
}
