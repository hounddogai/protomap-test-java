package com.acme.finance.investor.nav.navcheckpoint;

import java.util.List;

/** A rule a nav mapping must pass. Check returns its problems, or none. */
public interface NavMappingRule {
    List<String> check(NavMapping item);
}
