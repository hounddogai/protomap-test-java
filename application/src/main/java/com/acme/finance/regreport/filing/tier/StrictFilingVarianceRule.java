package com.acme.finance.regreport.filing.tier;

import java.util.List;

/** A rule a strict filing variance must pass. Check returns its problems, or none. */
public interface StrictFilingVarianceRule {
    List<String> check(StrictFilingVariance item);
}
