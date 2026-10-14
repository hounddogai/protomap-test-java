package com.acme.finance.taxops.taxlot.audit;

/** One step of the lenient tax lot audit calculation. */
public interface LenientTaxLotAuditAdjuster {
    String describe();

    double adjust(LenientTaxLotAudit item, double value);
}
