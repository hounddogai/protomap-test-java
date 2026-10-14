package com.acme.finance.credit.covenant.metric;

import java.util.List;

/** A rule a covenant rule must pass. Check returns its problems, or none. */
public interface CovenantRuleRule {
    List<String> check(CovenantRule item);
}
