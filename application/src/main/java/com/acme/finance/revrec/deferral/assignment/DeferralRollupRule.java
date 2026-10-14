package com.acme.finance.revrec.deferral.assignment;

import java.util.List;

/** A rule a deferral rollup must pass. Check returns its problems, or none. */
public interface DeferralRollupRule {
    List<String> check(DeferralRollup item);
}
