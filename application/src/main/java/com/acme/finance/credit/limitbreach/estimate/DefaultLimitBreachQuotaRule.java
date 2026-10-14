package com.acme.finance.credit.limitbreach.estimate;

import java.util.List;

/** A rule a default limit breach quota must pass. Check returns its problems, or none. */
public interface DefaultLimitBreachQuotaRule {
    List<String> check(DefaultLimitBreachQuota item);
}
