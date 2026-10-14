package com.acme.finance.taxops.taxlot.request;

/** One step of the tax lot assignment calculation. */
public interface TaxLotAssignmentModifier {
    String describe();

    double adjust(TaxLotAssignment item, double value);
}
