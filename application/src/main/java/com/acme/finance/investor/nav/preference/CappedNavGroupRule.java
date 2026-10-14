package com.acme.finance.investor.nav.preference;

import java.util.List;

/** A rule a capped nav group must pass. Check returns its problems, or none. */
public interface CappedNavGroupRule {
    List<String> check(CappedNavGroup item);
}
