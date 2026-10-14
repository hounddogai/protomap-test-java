package com.acme.finance.revrec.standaloneprice.pricequota;

/** One step of the regional standalone price summary calculation. */
public interface RegionalStandalonePriceSummaryModifier {
    String describe();

    double adjust(RegionalStandalonePriceSummary item, double value);
}
