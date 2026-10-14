package com.acme.finance.revrec.deferral.review;

import java.util.List;

/** A rule a tiered deferral rollup must pass. Check returns its problems, or none. */
public interface TieredDeferralRollupRule {
    List<String> check(TieredDeferralRollup item);
}
