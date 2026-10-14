package com.acme.finance.credit.limitbreach.agreement;

import java.util.List;

/** A rule a limit breach checkpoint must pass. Check returns its problems, or none. */
public interface LimitBreachCheckpointRule {
    List<String> check(LimitBreachCheckpoint item);
}
