package com.acme.finance.revrec.deferral.window;

import java.util.List;

/** A rule a pending deferral checkpoint must pass. Check returns its problems, or none. */
public interface PendingDeferralCheckpointRule {
    List<String> check(PendingDeferralCheckpoint item);
}
