package com.acme.finance.investor.distribution.distributionmanifest;

import java.util.List;

/** A rule a distribution quota must pass. Check returns its problems, or none. */
public interface DistributionQuotaRule {
    List<String> check(DistributionQuota item);
}
