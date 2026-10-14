package com.acme.finance.taxops.taxlot.schedule;

import java.util.List;

/** A rule a regional tax lot allocation must pass. Check returns its problems, or none. */
public interface RegionalTaxLotAllocationRule {
    List<String> check(RegionalTaxLotAllocation item);
}
