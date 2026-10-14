package com.acme.finance.taxops.taxreturn.group;

import java.util.List;

/** A rule a tax return slot must pass. Check returns its problems, or none. */
public interface TaxReturnSlotRule {
    List<String> check(TaxReturnSlot item);
}
