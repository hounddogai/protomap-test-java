package com.acme.finance.investor.nav.draft;

import java.util.List;

/** A rule a global nav threshold must pass. Check returns its problems, or none. */
public interface GlobalNavThresholdRule {
    List<String> check(GlobalNavThreshold item);
}
