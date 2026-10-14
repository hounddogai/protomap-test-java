package com.acme.finance.spendctl.policybreach.rollup;

import java.util.List;

/** A rule a regional policy breach quota must pass. Check returns its problems, or none. */
public interface RegionalPolicyBreachQuotaRule {
    List<String> check(RegionalPolicyBreachQuota item);
}
