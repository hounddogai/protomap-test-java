package com.acme.finance.closeops.elimination.policy;

import java.util.List;

/** A rule a elimination request must pass. Check returns its problems, or none. */
public interface EliminationRequestRule {
    List<String> check(EliminationRequest item);
}
