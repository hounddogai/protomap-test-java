package com.acme.finance.revrec.deferral.audit;

import java.util.List;

/** A rule a tiered deferral snapshot must pass. Check returns its problems, or none. */
public interface TieredDeferralSnapshotRule {
    List<String> check(TieredDeferralSnapshot item);
}
