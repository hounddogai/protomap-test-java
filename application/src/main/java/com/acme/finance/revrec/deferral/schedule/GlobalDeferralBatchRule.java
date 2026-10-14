package com.acme.finance.revrec.deferral.schedule;

import java.util.List;

/** A rule a global deferral batch must pass. Check returns its problems, or none. */
public interface GlobalDeferralBatchRule {
    List<String> check(GlobalDeferralBatch item);
}
