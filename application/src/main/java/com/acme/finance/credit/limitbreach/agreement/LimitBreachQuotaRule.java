package com.acme.finance.credit.limitbreach.agreement;

import java.util.List;

/** A rule a limit breach quota must pass. Check returns its problems, or none. */
public interface LimitBreachQuotaRule {
    List<String> check(LimitBreachQuota item);
}
