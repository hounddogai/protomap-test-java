package com.acme.finance.taxops.taxlot.cycle;

import java.util.List;

/** A rule a pending tax lot cycle must pass. Check returns its problems, or none. */
public interface PendingTaxLotCycleRule {
    List<String> check(PendingTaxLotCycle item);
}
