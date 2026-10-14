package com.acme.finance.investor.nav.digest;

import java.util.List;

/** A rule a nav group must pass. Check returns its problems, or none. */
public interface NavGroupRule {
    List<String> check(NavGroup item);
}
