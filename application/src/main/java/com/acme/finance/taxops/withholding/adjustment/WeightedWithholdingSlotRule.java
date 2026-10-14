package com.acme.finance.taxops.withholding.adjustment;

import java.util.List;

/** A rule a weighted withholding slot must pass. Check returns its problems, or none. */
public interface WeightedWithholdingSlotRule {
    List<String> check(WeightedWithholdingSlot item);
}
