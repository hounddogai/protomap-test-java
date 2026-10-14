package com.acme.finance.taxops.taxlot.schedule;

import java.util.List;

/** A rule a tax lot target must pass. Check returns its problems, or none. */
public interface TaxLotTargetRule {
    List<String> check(TaxLotTarget item);
}
