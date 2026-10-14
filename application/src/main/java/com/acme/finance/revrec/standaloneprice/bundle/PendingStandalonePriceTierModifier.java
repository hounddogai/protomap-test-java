package com.acme.finance.revrec.standaloneprice.bundle;

/** One step of the pending standalone price tier calculation. */
public interface PendingStandalonePriceTierModifier {
    String describe();

    double adjust(PendingStandalonePriceTier item, double value);
}
