package com.acme.finance.spendctl.policybreach.audit;

import java.util.List;

/** A rule a policy breach override must pass. Check returns its problems, or none. */
public interface PolicyBreachOverrideRule {
    List<String> check(PolicyBreachOverride item);
}
