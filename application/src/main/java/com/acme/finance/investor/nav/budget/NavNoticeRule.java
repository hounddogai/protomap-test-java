package com.acme.finance.investor.nav.budget;

import java.util.List;

/** A rule a nav notice must pass. Check returns its problems, or none. */
public interface NavNoticeRule {
    List<String> check(NavNotice item);
}
