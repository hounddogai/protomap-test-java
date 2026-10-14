package com.acme.finance.revrec.deferral.checkpoint;

import java.util.List;

/** A rule a adaptive deferral checkpoint must pass. Check returns its problems, or none. */
public interface AdaptiveDeferralCheckpointRule {
    List<String> check(AdaptiveDeferralCheckpoint item);
}
