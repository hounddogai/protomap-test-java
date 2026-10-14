package com.acme.finance.credit.creditline.checkpoint;

import java.util.List;

/** A rule a credit line checkpoint must pass. Check returns its problems, or none. */
public interface CreditLineCheckpointRule {
    List<String> check(CreditLineCheckpoint item);
}
