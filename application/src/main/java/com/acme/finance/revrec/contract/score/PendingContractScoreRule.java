package com.acme.finance.revrec.contract.score;

import java.util.List;

/** A rule a pending contract score must pass. Check returns its problems, or none. */
public interface PendingContractScoreRule {
    List<String> check(PendingContractScore item);
}
