package com.acme.finance.spendctl.policybreach.metric;

import java.util.List;

/** A rule a policy breach group must pass. Check returns its problems, or none. */
public interface PolicyBreachGroupRule {
    List<String> check(PolicyBreachGroup item);
}
