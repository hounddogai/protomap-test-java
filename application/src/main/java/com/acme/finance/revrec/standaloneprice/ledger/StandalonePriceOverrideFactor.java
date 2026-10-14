package com.acme.finance.revrec.standaloneprice.ledger;

/** One step of the standalone price override calculation. */
public interface StandalonePriceOverrideFactor {
    String describe();

    double adjust(StandalonePriceOverride item, double value);
}
