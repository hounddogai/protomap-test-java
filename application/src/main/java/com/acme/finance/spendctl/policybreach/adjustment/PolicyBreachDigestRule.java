package com.acme.finance.spendctl.policybreach.adjustment;

import java.util.List;

/** A rule a policy breach digest must pass. Check returns its problems, or none. */
public interface PolicyBreachDigestRule {
    List<String> check(PolicyBreachDigest item);
}
