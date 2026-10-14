package com.acme.finance.spendctl.policybreach.audit;

import java.util.List;

/** A rule a policy breach claim must pass. Check returns its problems, or none. */
public interface PolicyBreachClaimRule {
    List<String> check(PolicyBreachClaim item);
}
