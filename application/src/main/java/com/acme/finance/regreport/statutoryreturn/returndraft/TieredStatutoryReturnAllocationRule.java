package com.acme.finance.regreport.statutoryreturn.returndraft;

import java.util.List;

/** A rule a tiered statutory return allocation must pass. Check returns its problems, or none. */
public interface TieredStatutoryReturnAllocationRule {
    List<String> check(TieredStatutoryReturnAllocation item);
}
