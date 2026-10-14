package com.acme.finance.revrec.billing.score;

import java.util.List;

/** A rule a billing score must pass. Check returns its problems, or none. */
public interface BillingScoreRule {
    List<String> check(BillingScore item);
}
