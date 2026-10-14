package com.acme.finance.revrec.deferral.allocation;

import java.util.List;

/** A rule a deferral batch must pass. Check returns its problems, or none. */
public interface DeferralBatchRule {
    List<String> check(DeferralBatch item);
}
