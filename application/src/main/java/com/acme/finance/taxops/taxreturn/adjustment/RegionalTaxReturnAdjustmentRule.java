package com.acme.finance.taxops.taxreturn.adjustment;

import java.util.List;

/** A rule a regional tax return adjustment must pass. Check returns its problems, or none. */
public interface RegionalTaxReturnAdjustmentRule {
    List<String> check(RegionalTaxReturnAdjustment item);
}
