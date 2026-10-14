package com.acme.finance.taxops.withholding.template;

import java.util.List;

/** A rule a fallback withholding slot must pass. Check returns its problems, or none. */
public interface FallbackWithholdingSlotRule {
    List<String> check(FallbackWithholdingSlot item);
}
