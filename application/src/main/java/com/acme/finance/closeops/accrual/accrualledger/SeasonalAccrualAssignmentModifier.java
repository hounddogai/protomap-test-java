package com.acme.finance.closeops.accrual.accrualledger;

/** One step of the seasonal accrual assignment calculation. */
public interface SeasonalAccrualAssignmentModifier {
    String describe();

    double adjust(SeasonalAccrualAssignment item, double value);
}
