package com.acme.finance.investor.distribution.batch;

import java.util.List;

/** A rule a distribution window must pass. Check returns its problems, or none. */
public interface DistributionWindowRule {
    List<String> check(DistributionWindow item);
}
