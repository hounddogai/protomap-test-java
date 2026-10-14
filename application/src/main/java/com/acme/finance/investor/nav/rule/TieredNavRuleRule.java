package com.acme.finance.investor.nav.rule;

import java.util.List;

/** A rule a tiered nav rule must pass. Check returns its problems, or none. */
public interface TieredNavRuleRule {
    List<String> check(TieredNavRule item);
}
