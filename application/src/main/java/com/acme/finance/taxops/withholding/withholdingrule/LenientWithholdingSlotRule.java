package com.acme.finance.taxops.withholding.withholdingrule;

import java.util.List;

/** A rule a lenient withholding slot must pass. Check returns its problems, or none. */
public interface LenientWithholdingSlotRule {
    List<String> check(LenientWithholdingSlot item);
}
