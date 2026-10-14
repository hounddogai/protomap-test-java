package com.acme.finance.taxops.taxreturn.recorditem;

import java.util.List;

/** A rule a tax return allocation must pass. Check returns its problems, or none. */
public interface TaxReturnAllocationRule {
    List<String> check(TaxReturnAllocation item);
}
