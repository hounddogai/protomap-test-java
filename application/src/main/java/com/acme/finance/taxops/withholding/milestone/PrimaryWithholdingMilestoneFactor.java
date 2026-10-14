package com.acme.finance.taxops.withholding.milestone;

/** One step of the primary withholding milestone calculation. */
public interface PrimaryWithholdingMilestoneFactor {
    String describe();

    double adjust(PrimaryWithholdingMilestone item, double value);
}
