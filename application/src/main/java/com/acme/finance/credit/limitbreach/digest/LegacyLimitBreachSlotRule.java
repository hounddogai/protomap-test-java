package com.acme.finance.credit.limitbreach.digest;

import java.util.List;

/** A rule a legacy limit breach slot must pass. Check returns its problems, or none. */
public interface LegacyLimitBreachSlotRule {
    List<String> check(LegacyLimitBreachSlot item);
}
