package com.acme.finance.spendctl.policybreach.batch;

import java.util.List;

/** A rule a policy breach entry must pass. Check returns its problems, or none. */
public interface PolicyBreachEntryRule {
    List<String> check(PolicyBreachEntry item);
}
