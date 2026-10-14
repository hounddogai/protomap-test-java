package com.acme.finance.spendctl.policybreach.rollup;

import java.util.List;

/** A rule a policy breach exception must pass. Check returns its problems, or none. */
public interface PolicyBreachExceptionRule {
    List<String> check(PolicyBreachException item);
}
