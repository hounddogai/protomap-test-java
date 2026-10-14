package com.acme.finance.revrec.standaloneprice.digest;

/** One step of the standalone price digest calculation. */
public interface StandalonePriceDigestStep {
    String describe();

    double adjust(StandalonePriceDigest item, double value);
}
