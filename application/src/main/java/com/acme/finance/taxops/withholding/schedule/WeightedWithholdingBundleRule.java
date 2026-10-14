package com.acme.finance.taxops.withholding.schedule;

import java.util.List;

/** A rule a weighted withholding bundle must pass. Check returns its problems, or none. */
public interface WeightedWithholdingBundleRule {
    List<String> check(WeightedWithholdingBundle item);
}
