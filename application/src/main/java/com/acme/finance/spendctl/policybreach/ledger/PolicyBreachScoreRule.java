package com.acme.finance.spendctl.policybreach.ledger;

import java.util.List;

/** A rule a policy breach score must pass. Check returns its problems, or none. */
public interface PolicyBreachScoreRule {
    List<String> check(PolicyBreachScore item);
}
