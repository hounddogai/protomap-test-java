package com.acme.finance.spendctl.policybreach.adjustment;

import java.util.List;

/** A rule a policy breach quota must pass. Check returns its problems, or none. */
public interface PolicyBreachQuotaRule {
    List<String> check(PolicyBreachQuota item);
}
