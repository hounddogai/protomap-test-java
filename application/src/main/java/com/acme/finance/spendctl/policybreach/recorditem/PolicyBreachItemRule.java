package com.acme.finance.spendctl.policybreach.recorditem;

import java.util.List;

/** A rule a policy breach item must pass. Check returns its problems, or none. */
public interface PolicyBreachItemRule {
    List<String> check(PolicyBreachItem item);
}
