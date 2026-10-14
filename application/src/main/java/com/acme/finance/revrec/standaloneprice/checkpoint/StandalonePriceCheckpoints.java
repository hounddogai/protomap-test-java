package com.acme.finance.revrec.standaloneprice.checkpoint;

import java.util.HashMap;

public final class StandalonePriceCheckpoints {
    private StandalonePriceCheckpoints() {}

    /** Starts a standalone price checkpoint in status planned. */
    public static StandalonePriceCheckpoint newStandalonePriceCheckpoint(String code, String name) {
        return new StandalonePriceCheckpoint(
                code,
                name,
                0,
                new HashMap<>(),
                "",
                0,
                "",
                0,
                StandalonePriceCheckpointStatus.PLANNED);
    }
}
