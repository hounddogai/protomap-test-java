package com.acme.finance.taxops.taxreturn.returngroup;

import java.util.List;

/** A rule a capped tax return slot must pass. Check returns its problems, or none. */
public interface CappedTaxReturnSlotRule {
    List<String> check(CappedTaxReturnSlot item);
}
