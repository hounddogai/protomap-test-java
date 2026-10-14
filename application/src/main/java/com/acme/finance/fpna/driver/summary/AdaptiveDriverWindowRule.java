package com.acme.finance.fpna.driver.summary;

import java.util.List;

/** A rule a adaptive driver window must pass. Check returns its problems, or none. */
public interface AdaptiveDriverWindowRule {
    List<String> check(AdaptiveDriverWindow item);
}
