package com.acme.finance.taxops.taxreturn.metric;

import java.util.List;

/** A rule a tax return cycle must pass. Check returns its problems, or none. */
public interface TaxReturnCycleRule {
    List<String> check(TaxReturnCycle item);
}
