package com.acme.finance.investor.nav.navdigest;

import java.util.List;

/** A rule a strict nav digest must pass. Check returns its problems, or none. */
public interface StrictNavDigestRule {
    List<String> check(StrictNavDigest item);
}
