package com.acme.finance.taxops.filing.filingadjustment;

import java.util.List;

/** A rule a regional filing baseline must pass. Check returns its problems, or none. */
public interface RegionalFilingBaselineRule {
    List<String> check(RegionalFilingBaseline item);
}
