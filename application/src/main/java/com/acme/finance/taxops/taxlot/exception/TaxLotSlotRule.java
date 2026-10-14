package com.acme.finance.taxops.taxlot.exception;

import java.util.List;

/** A rule a tax lot slot must pass. Check returns its problems, or none. */
public interface TaxLotSlotRule {
    List<String> check(TaxLotSlot item);
}
