package com.acme.finance.investor.allocation.metric;

/** One step of the regional allocation item calculation. */
public interface RegionalAllocationItemStep {
    String describe();

    double adjust(RegionalAllocationItem item, double value);
}
