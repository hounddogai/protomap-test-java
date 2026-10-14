package com.acme.finance.investor.distribution.review;

import java.util.List;

/** A rule a pending distribution override must pass. Check returns its problems, or none. */
public interface PendingDistributionOverrideRule {
    List<String> check(PendingDistributionOverride item);
}
