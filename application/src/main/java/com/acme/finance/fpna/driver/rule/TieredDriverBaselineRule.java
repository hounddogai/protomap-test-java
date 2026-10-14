package com.acme.finance.fpna.driver.rule;

import java.util.List;

/** A rule a tiered driver baseline must pass. Check returns its problems, or none. */
public interface TieredDriverBaselineRule {
    List<String> check(TieredDriverBaseline item);
}
