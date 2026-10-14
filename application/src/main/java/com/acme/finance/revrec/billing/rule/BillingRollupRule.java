package com.acme.finance.revrec.billing.rule;

import java.util.List;

/** A rule a billing rollup must pass. Check returns its problems, or none. */
public interface BillingRollupRule {
    List<String> check(BillingRollup item);
}
