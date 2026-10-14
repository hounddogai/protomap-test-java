package com.acme.finance.spendctl.policybreach.window;

import java.util.List;

/** A rule a policy breach request must pass. Check returns its problems, or none. */
public interface PolicyBreachRequestRule {
    List<String> check(PolicyBreachRequest item);
}
