package com.acme.finance.taxops.taxlot.forecast;

import java.util.List;

/** A rule a scheduled tax lot checkpoint must pass. Check returns its problems, or none. */
public interface ScheduledTaxLotCheckpointRule {
    List<String> check(ScheduledTaxLotCheckpoint item);
}
