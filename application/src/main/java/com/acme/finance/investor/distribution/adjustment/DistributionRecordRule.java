package com.acme.finance.investor.distribution.adjustment;

import java.util.List;

/** A rule a distribution record must pass. Check returns its problems, or none. */
public interface DistributionRecordRule {
    List<String> check(DistributionRecord item);
}
