package com.acme.finance.taxops.taxlot.checkpoint;

import java.util.List;

/** A rule a tax lot checkpoint must pass. Check returns its problems, or none. */
public interface TaxLotCheckpointRule {
    List<String> check(TaxLotCheckpoint item);
}
