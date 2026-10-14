package com.acme.finance.revrec.standaloneprice.checkpoint;

import java.util.ArrayList;
import java.util.List;

public final class StandalonePriceCheckpointRules {
    private StandalonePriceCheckpointRules() {}

    public static StandalonePriceCheckpointValidator defaultStandalonePriceCheckpointValidator() {
        return new StandalonePriceCheckpointValidator(
                new ArrayList<>(List.of(
                        new StandalonePriceCheckpointEntityCodeLengthRule(86400),
                        new StandalonePriceCheckpointContactEmailLengthRule(86400),
                        new StandalonePriceCheckpointAttemptsRangeRule(1000, 3600),
                        new StandalonePriceCheckpointNameLengthRule(255),
                        new StandalonePriceCheckpointStartsAtRangeRule(32, 3600))));
    }
}
