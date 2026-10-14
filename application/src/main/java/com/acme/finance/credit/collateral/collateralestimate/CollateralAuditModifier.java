package com.acme.finance.credit.collateral.collateralestimate;

/** One step of the collateral audit calculation. */
public interface CollateralAuditModifier {
    String describe();

    double adjust(CollateralAudit item, double value);
}
