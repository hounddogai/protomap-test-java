package com.acme.finance.revrec.deferral.baseline;

import java.util.List;

/** A rule a capped deferral checkpoint must pass. Check returns its problems, or none. */
public interface CappedDeferralCheckpointRule {
    List<String> check(CappedDeferralCheckpoint item);
}
