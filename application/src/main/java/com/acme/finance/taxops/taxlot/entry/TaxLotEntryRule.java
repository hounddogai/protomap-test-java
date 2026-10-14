package com.acme.finance.taxops.taxlot.entry;

import java.util.List;

/** A rule a tax lot entry must pass. Check returns its problems, or none. */
public interface TaxLotEntryRule {
    List<String> check(TaxLotEntry item);
}
