package com.acme.finance.investor.nav.threshold;

import java.util.List;

/** A rule a nav rule must pass. Check returns its problems, or none. */
public interface NavRuleRule {
    List<String> check(NavRule item);
}
