package com.acme.finance.spendctl.spendlimit.budget;

import java.util.List;

/** A rule a spend limit slot must pass. Check returns its problems, or none. */
public interface SpendLimitSlotRule {
    List<String> check(SpendLimitSlot item);
}
