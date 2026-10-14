package com.acme.finance.taxops.taxlot.cycle;

import java.util.List;

/** A rule a tax lot record must pass. Check returns its problems, or none. */
public interface TaxLotRecordRule {
    List<String> check(TaxLotRecord item);
}
