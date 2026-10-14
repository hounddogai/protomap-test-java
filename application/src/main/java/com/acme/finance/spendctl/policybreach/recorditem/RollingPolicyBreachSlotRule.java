package com.acme.finance.spendctl.policybreach.recorditem;

import java.util.List;

/** A rule a rolling policy breach slot must pass. Check returns its problems, or none. */
public interface RollingPolicyBreachSlotRule {
    List<String> check(RollingPolicyBreachSlot item);
}
