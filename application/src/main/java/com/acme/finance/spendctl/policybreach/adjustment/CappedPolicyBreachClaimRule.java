package com.acme.finance.spendctl.policybreach.adjustment;

import java.util.List;

/** A rule a capped policy breach claim must pass. Check returns its problems, or none. */
public interface CappedPolicyBreachClaimRule {
    List<String> check(CappedPolicyBreachClaim item);
}
