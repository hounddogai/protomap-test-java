package com.acme.finance.taxops.taxlot.forecast;

import java.util.List;

/** A rule a tax lot adjustment must pass. Check returns its problems, or none. */
public interface TaxLotAdjustmentRule {
    List<String> check(TaxLotAdjustment item);
}
