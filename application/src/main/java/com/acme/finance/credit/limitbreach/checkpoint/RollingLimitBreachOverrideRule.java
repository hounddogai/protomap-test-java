package com.acme.finance.credit.limitbreach.checkpoint;

import java.util.List;

/** A rule a rolling limit breach override must pass. Check returns its problems, or none. */
public interface RollingLimitBreachOverrideRule {
    List<String> check(RollingLimitBreachOverride item);
}
