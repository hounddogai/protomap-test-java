package com.acme.finance.fpna.driver.plan;

import java.util.List;

/** A rule a fallback driver target must pass. Check returns its problems, or none. */
public interface FallbackDriverTargetRule {
    List<String> check(FallbackDriverTarget item);
}
