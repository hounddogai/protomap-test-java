package com.acme.finance.investor.nav.template;

import java.util.List;

/** A rule a tiered nav threshold must pass. Check returns its problems, or none. */
public interface TieredNavThresholdRule {
    List<String> check(TieredNavThreshold item);
}
