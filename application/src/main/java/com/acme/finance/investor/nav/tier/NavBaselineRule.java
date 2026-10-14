package com.acme.finance.investor.nav.tier;

import java.util.List;

/** A rule a nav baseline must pass. Check returns its problems, or none. */
public interface NavBaselineRule {
    List<String> check(NavBaseline item);
}
