package com.acme.finance.credit.limitbreach.milestone;

import java.util.List;

/** A rule a primary limit breach checkpoint must pass. Check returns its problems, or none. */
public interface PrimaryLimitBreachCheckpointRule {
    List<String> check(PrimaryLimitBreachCheckpoint item);
}
