package com.acme.finance.revrec.deferral.slot;

import java.util.List;

/** A rule a deferral snapshot must pass. Check returns its problems, or none. */
public interface DeferralSnapshotRule {
    List<String> check(DeferralSnapshot item);
}
