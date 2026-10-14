package com.acme.finance.spendctl.policybreach.review;

import java.util.List;

/** A rule a strict policy breach claim must pass. Check returns its problems, or none. */
public interface StrictPolicyBreachClaimRule {
    List<String> check(StrictPolicyBreachClaim item);
}
