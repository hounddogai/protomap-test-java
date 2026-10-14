package com.acme.finance.revrec.standaloneprice.score;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ManualStandalonePriceMilestoneEngines {
    private ManualStandalonePriceMilestoneEngines() {}

    public static ManualStandalonePriceMilestoneEngine defaultManualStandalonePriceMilestoneEngine() {
        return new ManualStandalonePriceMilestoneEngine(
                new ArrayList<>(List.of(
                        new TitleManualStandalonePriceMilestoneAdjuster(new HashMap<>(Map.of("south", 1.26))),
                        new ManualStandalonePriceMilestoneGraceDaysOffsetAdjuster(1.79),
                        new CapManualStandalonePriceMilestoneAdjuster(25062.0))),
                new ArrayList<>(),
                3.4,
                22217.3);
    }
}
