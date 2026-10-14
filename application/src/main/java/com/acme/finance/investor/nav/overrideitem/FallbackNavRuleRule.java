package com.acme.finance.investor.nav.overrideitem;

import java.util.List;

/** A rule a fallback nav rule must pass. Check returns its problems, or none. */
public interface FallbackNavRuleRule {
    List<String> check(FallbackNavRule item);
}
