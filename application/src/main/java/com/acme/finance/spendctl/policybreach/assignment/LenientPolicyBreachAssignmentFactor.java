package com.acme.finance.spendctl.policybreach.assignment;

/** One step of the lenient policy breach assignment calculation. */
public interface LenientPolicyBreachAssignmentFactor {
    String describe();

    double adjust(LenientPolicyBreachAssignment item, double value);
}
