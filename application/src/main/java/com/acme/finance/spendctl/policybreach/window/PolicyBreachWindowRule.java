package com.acme.finance.spendctl.policybreach.window;

import java.util.List;

/** A rule a policy breach window must pass. Check returns its problems, or none. */
public interface PolicyBreachWindowRule {
    List<String> check(PolicyBreachWindow item);
}
