package com.acme.finance.spendctl.policybreach.overrideitem;

import java.util.List;

/** A rule a policy breach slot must pass. Check returns its problems, or none. */
public interface PolicyBreachSlotRule {
    List<String> check(PolicyBreachSlot item);
}
