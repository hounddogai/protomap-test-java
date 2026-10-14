package com.acme.finance.taxops.taxlot.group;

/** One step of the tax lot audit calculation. */
public interface TaxLotAuditModifier {
    String describe();

    double adjust(TaxLotAudit item, double value);
}
