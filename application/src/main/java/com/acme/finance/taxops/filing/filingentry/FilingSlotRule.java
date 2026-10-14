package com.acme.finance.taxops.filing.filingentry;

import java.util.List;

/** A rule a filing slot must pass. Check returns its problems, or none. */
public interface FilingSlotRule {
    List<String> check(FilingSlot item);
}
