package com.acme.finance.investor.nav.batch;

import java.util.List;

/** A rule a nav estimate must pass. Check returns its problems, or none. */
public interface NavEstimateRule {
    List<String> check(NavEstimate item);
}
