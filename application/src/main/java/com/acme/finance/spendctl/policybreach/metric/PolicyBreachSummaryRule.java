package com.acme.finance.spendctl.policybreach.metric;

import java.util.List;

/** A rule a policy breach summary must pass. Check returns its problems, or none. */
public interface PolicyBreachSummaryRule {
    List<String> check(PolicyBreachSummary item);
}
