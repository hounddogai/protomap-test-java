package com.acme.finance.fpna.driver.driverrule;

import java.util.List;

/** A rule a fallback driver baseline must pass. Check returns its problems, or none. */
public interface FallbackDriverBaselineRule {
    List<String> check(FallbackDriverBaseline item);
}
