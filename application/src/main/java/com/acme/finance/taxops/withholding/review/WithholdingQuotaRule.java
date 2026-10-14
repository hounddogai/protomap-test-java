package com.acme.finance.taxops.withholding.review;

import java.util.List;

/** A rule a withholding quota must pass. Check returns its problems, or none. */
public interface WithholdingQuotaRule {
    List<String> check(WithholdingQuota item);
}
