package com.acme.finance.credit.limitbreach.baseline;

import java.util.List;

/** A rule a pending limit breach digest must pass. Check returns its problems, or none. */
public interface PendingLimitBreachDigestRule {
    List<String> check(PendingLimitBreachDigest item);
}
