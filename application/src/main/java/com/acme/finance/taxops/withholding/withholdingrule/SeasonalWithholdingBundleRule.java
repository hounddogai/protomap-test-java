package com.acme.finance.taxops.withholding.withholdingrule;

import java.util.List;

/** A rule a seasonal withholding bundle must pass. Check returns its problems, or none. */
public interface SeasonalWithholdingBundleRule {
    List<String> check(SeasonalWithholdingBundle item);
}
