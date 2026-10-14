package com.acme.finance.credit.limitbreach.digest;

import java.util.List;

/** A rule a limit breach digest must pass. Check returns its problems, or none. */
public interface LimitBreachDigestRule {
    List<String> check(LimitBreachDigest item);
}
