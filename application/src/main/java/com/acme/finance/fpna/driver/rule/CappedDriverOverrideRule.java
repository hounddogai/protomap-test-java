package com.acme.finance.fpna.driver.rule;

import java.util.List;

/** A rule a capped driver override must pass. Check returns its problems, or none. */
public interface CappedDriverOverrideRule {
    List<String> check(CappedDriverOverride item);
}
