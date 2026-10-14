package com.acme.finance.fpna.driver.ledger;

import java.util.List;

/** A rule a default driver tier must pass. Check returns its problems, or none. */
public interface DefaultDriverTierRule {
    List<String> check(DefaultDriverTier item);
}
