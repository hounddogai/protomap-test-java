package com.acme.finance.taxops.taxreturn.group;

import java.util.List;

/** A rule a tax return adjustment must pass. Check returns its problems, or none. */
public interface TaxReturnAdjustmentRule {
    List<String> check(TaxReturnAdjustment item);
}
