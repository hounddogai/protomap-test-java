package com.acme.finance.investor.allocation.item;

/** One step of the allocation item calculation. */
public interface AllocationItemFactor {
    String describe();

    double adjust(AllocationItem item, double value);
}
