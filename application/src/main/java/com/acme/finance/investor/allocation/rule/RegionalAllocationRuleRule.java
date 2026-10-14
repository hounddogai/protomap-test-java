package com.acme.finance.investor.allocation.rule;

import java.util.List;

/** A rule a regional allocation rule must pass. Check returns its problems, or none. */
public interface RegionalAllocationRuleRule {
    List<String> check(RegionalAllocationRule item);
}
