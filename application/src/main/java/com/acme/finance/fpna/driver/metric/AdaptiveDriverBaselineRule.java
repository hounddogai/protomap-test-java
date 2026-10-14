package com.acme.finance.fpna.driver.metric;

import java.util.List;

/** A rule a adaptive driver baseline must pass. Check returns its problems, or none. */
public interface AdaptiveDriverBaselineRule {
    List<String> check(AdaptiveDriverBaseline item);
}
