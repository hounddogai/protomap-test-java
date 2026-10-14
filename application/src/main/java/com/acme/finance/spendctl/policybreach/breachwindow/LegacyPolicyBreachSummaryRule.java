package com.acme.finance.spendctl.policybreach.breachwindow;

import java.util.List;

/** A rule a legacy policy breach summary must pass. Check returns its problems, or none. */
public interface LegacyPolicyBreachSummaryRule {
    List<String> check(LegacyPolicyBreachSummary item);
}
