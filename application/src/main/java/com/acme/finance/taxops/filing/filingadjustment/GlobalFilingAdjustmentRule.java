package com.acme.finance.taxops.filing.filingadjustment;

import java.util.List;

/** A rule a global filing adjustment must pass. Check returns its problems, or none. */
public interface GlobalFilingAdjustmentRule {
    List<String> check(GlobalFilingAdjustment item);
}
