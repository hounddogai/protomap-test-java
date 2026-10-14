package com.acme.finance.revrec.standaloneprice.score;

/** One step of the standalone price policy calculation. */
public interface StandalonePricePolicyModifier {
    String describe();

    double adjust(StandalonePricePolicy item, double value);
}
