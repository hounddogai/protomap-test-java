package com.acme.finance.spendctl.spendlimit.limitrule;

import java.util.List;

/** A rule a batched spend limit slot must pass. Check returns its problems, or none. */
public interface BatchedSpendLimitSlotRule {
    List<String> check(BatchedSpendLimitSlot item);
}
