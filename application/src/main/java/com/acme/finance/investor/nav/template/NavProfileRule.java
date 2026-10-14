package com.acme.finance.investor.nav.template;

import java.util.List;

/** A rule a nav profile must pass. Check returns its problems, or none. */
public interface NavProfileRule {
    List<String> check(NavProfile item);
}
