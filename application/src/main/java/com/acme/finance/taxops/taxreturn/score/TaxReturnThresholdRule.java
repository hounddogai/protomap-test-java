package com.acme.finance.taxops.taxreturn.score;

import java.util.List;

/** A rule a tax return threshold must pass. Check returns its problems, or none. */
public interface TaxReturnThresholdRule {
    List<String> check(TaxReturnThreshold item);
}
