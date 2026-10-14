package com.acme.finance.revrec.standaloneprice.ledger;

import java.util.List;

/** A rule a standalone price override must pass. Check returns its problems, or none. */
public interface StandalonePriceOverrideRule {
    List<String> check(StandalonePriceOverride item);
}
