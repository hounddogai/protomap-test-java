package com.acme.finance.credit.limitbreach.snapshot;

import java.util.List;

/** A rule a limit breach slot must pass. Check returns its problems, or none. */
public interface LimitBreachSlotRule {
    List<String> check(LimitBreachSlot item);
}
