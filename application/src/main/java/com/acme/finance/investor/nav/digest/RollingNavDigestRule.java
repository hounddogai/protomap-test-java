package com.acme.finance.investor.nav.digest;

import java.util.List;

/** A rule a rolling nav digest must pass. Check returns its problems, or none. */
public interface RollingNavDigestRule {
    List<String> check(RollingNavDigest item);
}
