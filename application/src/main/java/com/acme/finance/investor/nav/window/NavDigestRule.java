package com.acme.finance.investor.nav.window;

import java.util.List;

/** A rule a nav digest must pass. Check returns its problems, or none. */
public interface NavDigestRule {
    List<String> check(NavDigest item);
}
