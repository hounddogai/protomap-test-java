package com.acme.finance.fpna.variance.bundle;

import java.util.List;

/** A rule a variance quota must pass. Check returns its problems, or none. */
public interface VarianceQuotaRule {
    List<String> check(VarianceQuota item);
}
