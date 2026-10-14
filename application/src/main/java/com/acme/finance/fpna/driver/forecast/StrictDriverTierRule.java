package com.acme.finance.fpna.driver.forecast;

import java.util.List;

/** A rule a strict driver tier must pass. Check returns its problems, or none. */
public interface StrictDriverTierRule {
    List<String> check(StrictDriverTier item);
}
