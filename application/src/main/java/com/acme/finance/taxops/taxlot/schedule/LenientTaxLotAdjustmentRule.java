package com.acme.finance.taxops.taxlot.schedule;

import java.util.List;

/** A rule a lenient tax lot adjustment must pass. Check returns its problems, or none. */
public interface LenientTaxLotAdjustmentRule {
    List<String> check(LenientTaxLotAdjustment item);
}
