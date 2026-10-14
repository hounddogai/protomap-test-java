package com.acme.finance.leasing.renewal.tier;

import java.util.List;

/** A rule a renewal variance must pass. Check returns its problems, or none. */
public interface RenewalVarianceRule {
    List<String> check(RenewalVariance item);
}
