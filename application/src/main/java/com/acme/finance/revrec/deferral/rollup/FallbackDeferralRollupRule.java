package com.acme.finance.revrec.deferral.rollup;

import java.util.List;

/** A rule a fallback deferral rollup must pass. Check returns its problems, or none. */
public interface FallbackDeferralRollupRule {
    List<String> check(FallbackDeferralRollup item);
}
