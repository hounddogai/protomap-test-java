package com.acme.finance.spendctl.policybreach.overrideitem;

import java.util.List;

/** A rule a primary policy breach override must pass. Check returns its problems, or none. */
public interface PrimaryPolicyBreachOverrideRule {
    List<String> check(PrimaryPolicyBreachOverride item);
}
