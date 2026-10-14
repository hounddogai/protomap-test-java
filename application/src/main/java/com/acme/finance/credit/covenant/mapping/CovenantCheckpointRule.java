package com.acme.finance.credit.covenant.mapping;

import java.util.List;

/** A rule a covenant checkpoint must pass. Check returns its problems, or none. */
public interface CovenantCheckpointRule {
    List<String> check(CovenantCheckpoint item);
}
