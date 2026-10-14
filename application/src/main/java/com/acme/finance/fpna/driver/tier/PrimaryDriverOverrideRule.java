package com.acme.finance.fpna.driver.tier;

import java.util.List;

/** A rule a primary driver override must pass. Check returns its problems, or none. */
public interface PrimaryDriverOverrideRule {
    List<String> check(PrimaryDriverOverride item);
}
