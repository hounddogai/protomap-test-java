package com.acme.finance.revrec.deferral.summary;

import java.util.List;

/** A rule a deferral checkpoint must pass. Check returns its problems, or none. */
public interface DeferralCheckpointRule {
    List<String> check(DeferralCheckpoint item);
}
