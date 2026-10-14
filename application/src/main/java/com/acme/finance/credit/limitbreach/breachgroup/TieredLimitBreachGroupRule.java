package com.acme.finance.credit.limitbreach.breachgroup;

import java.util.List;

/** A rule a tiered limit breach group must pass. Check returns its problems, or none. */
public interface TieredLimitBreachGroupRule {
    List<String> check(TieredLimitBreachGroup item);
}
