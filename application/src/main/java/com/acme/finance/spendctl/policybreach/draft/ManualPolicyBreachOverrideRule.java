package com.acme.finance.spendctl.policybreach.draft;

import java.util.List;

/** A rule a manual policy breach override must pass. Check returns its problems, or none. */
public interface ManualPolicyBreachOverrideRule {
    List<String> check(ManualPolicyBreachOverride item);
}
