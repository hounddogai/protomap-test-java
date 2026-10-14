package com.acme.finance.taxops.taxlot.rollup;

import java.util.List;

/** A rule a tax lot rollup must pass. Check returns its problems, or none. */
public interface TaxLotRollupRule {
    List<String> check(TaxLotRollup item);
}
