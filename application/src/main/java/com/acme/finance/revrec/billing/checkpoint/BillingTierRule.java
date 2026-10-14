package com.acme.finance.revrec.billing.checkpoint;

import java.util.List;

/** A rule a billing tier must pass. Check returns its problems, or none. */
public interface BillingTierRule {
    List<String> check(BillingTier item);
}
