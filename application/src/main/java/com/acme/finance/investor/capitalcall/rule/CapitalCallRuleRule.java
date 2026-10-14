package com.acme.finance.investor.capitalcall.rule;

import java.util.List;

/** A rule a capital call rule must pass. Check returns its problems, or none. */
public interface CapitalCallRuleRule {
    List<String> check(CapitalCallRule item);
}
