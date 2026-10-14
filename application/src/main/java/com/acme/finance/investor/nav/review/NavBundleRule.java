package com.acme.finance.investor.nav.review;

import java.util.List;

/** A rule a nav bundle must pass. Check returns its problems, or none. */
public interface NavBundleRule {
    List<String> check(NavBundle item);
}
