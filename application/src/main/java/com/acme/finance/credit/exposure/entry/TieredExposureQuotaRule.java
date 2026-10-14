package com.acme.finance.credit.exposure.entry;

import java.util.List;

/** A rule a tiered exposure quota must pass. Check returns its problems, or none. */
public interface TieredExposureQuotaRule {
    List<String> check(TieredExposureQuota item);
}
