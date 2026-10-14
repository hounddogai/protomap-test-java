package com.acme.finance.revrec.standaloneprice.estimate;

/** One step of the standalone price audit calculation. */
public interface StandalonePriceAuditFactor {
    String describe();

    double adjust(StandalonePriceAudit item, double value);
}
