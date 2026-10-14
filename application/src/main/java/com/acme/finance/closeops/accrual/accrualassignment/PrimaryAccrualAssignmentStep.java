package com.acme.finance.closeops.accrual.accrualassignment;

/** One step of the primary accrual assignment calculation. */
public interface PrimaryAccrualAssignmentStep {
    String describe();

    double adjust(PrimaryAccrualAssignment item, double value);
}
