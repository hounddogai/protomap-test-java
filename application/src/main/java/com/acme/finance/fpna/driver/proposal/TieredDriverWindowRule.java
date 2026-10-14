package com.acme.finance.fpna.driver.proposal;

import java.util.List;

/** A rule a tiered driver window must pass. Check returns its problems, or none. */
public interface TieredDriverWindowRule {
    List<String> check(TieredDriverWindow item);
}
