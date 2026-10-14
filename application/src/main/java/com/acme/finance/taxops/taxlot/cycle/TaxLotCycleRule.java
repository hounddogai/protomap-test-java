package com.acme.finance.taxops.taxlot.cycle;

import java.util.List;

/** A rule a tax lot cycle must pass. Check returns its problems, or none. */
public interface TaxLotCycleRule {
    List<String> check(TaxLotCycle item);
}
