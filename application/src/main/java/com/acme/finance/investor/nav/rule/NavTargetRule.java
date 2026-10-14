package com.acme.finance.investor.nav.rule;

import java.util.List;

/** A rule a nav target must pass. Check returns its problems, or none. */
public interface NavTargetRule {
    List<String> check(NavTarget item);
}
