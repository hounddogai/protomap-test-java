package com.acme.finance.taxops.taxlot.forecast;

import java.util.List;

/** A rule a pending tax lot checkpoint must pass. Check returns its problems, or none. */
public interface PendingTaxLotCheckpointRule {
    List<String> check(PendingTaxLotCheckpoint item);
}
