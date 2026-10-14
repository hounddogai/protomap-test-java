package com.acme.finance.credit.exposure.claim;

import java.util.List;

/** A rule a exposure quota must pass. Check returns its problems, or none. */
public interface ExposureQuotaRule {
    List<String> check(ExposureQuota item);
}
