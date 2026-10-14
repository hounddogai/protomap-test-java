package com.acme.finance.closeops.elimination.quota;

import java.util.List;

/** A rule a elimination rule must pass. Check returns its problems, or none. */
public interface EliminationRuleRule {
    List<String> check(EliminationRule item);
}
