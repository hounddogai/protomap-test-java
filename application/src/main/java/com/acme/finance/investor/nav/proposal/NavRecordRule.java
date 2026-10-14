package com.acme.finance.investor.nav.proposal;

import java.util.List;

/** A rule a nav record must pass. Check returns its problems, or none. */
public interface NavRecordRule {
    List<String> check(NavRecord item);
}
