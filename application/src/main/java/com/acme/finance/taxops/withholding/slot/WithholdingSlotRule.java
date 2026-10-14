package com.acme.finance.taxops.withholding.slot;

import java.util.List;

/** A rule a withholding slot must pass. Check returns its problems, or none. */
public interface WithholdingSlotRule {
    List<String> check(WithholdingSlot item);
}
