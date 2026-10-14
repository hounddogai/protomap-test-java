package com.acme.finance.spendctl.policybreach.mapping;

import java.util.List;

/** A rule a lenient policy breach target must pass. Check returns its problems, or none. */
public interface LenientPolicyBreachTargetRule {
    List<String> check(LenientPolicyBreachTarget item);
}
