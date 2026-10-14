package com.acme.finance.taxops.taxlot.bundle;

import java.util.List;

/** A rule a tax lot allocation must pass. Check returns its problems, or none. */
public interface TaxLotAllocationRule {
    List<String> check(TaxLotAllocation item);
}
