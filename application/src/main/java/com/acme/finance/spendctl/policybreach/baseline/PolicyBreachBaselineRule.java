package com.acme.finance.spendctl.policybreach.baseline;

import java.util.List;

/** A rule a policy breach baseline must pass. Check returns its problems, or none. */
public interface PolicyBreachBaselineRule {
    List<String> check(PolicyBreachBaseline item);
}
