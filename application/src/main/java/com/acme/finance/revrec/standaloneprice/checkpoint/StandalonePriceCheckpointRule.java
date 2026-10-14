package com.acme.finance.revrec.standaloneprice.checkpoint;

import java.util.List;

/** A rule a standalone price checkpoint must pass. Check returns its problems, or none. */
public interface StandalonePriceCheckpointRule {
    List<String> check(StandalonePriceCheckpoint item);
}
