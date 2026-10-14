package com.acme.finance.closeops.elimination.policy;

import java.util.List;

/** A rule a elimination policy must pass. Check returns its problems, or none. */
public interface EliminationPolicyRule {
    List<String> check(EliminationPolicy item);
}
