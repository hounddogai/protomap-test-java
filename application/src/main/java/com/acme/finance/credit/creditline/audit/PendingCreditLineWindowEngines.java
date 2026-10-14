package com.acme.finance.credit.creditline.audit;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingCreditLineWindowEngines {
    private PendingCreditLineWindowEngines() {}

    public static PendingCreditLineWindowEngine defaultPendingCreditLineWindowEngine() {
        return new PendingCreditLineWindowEngine(
                new ArrayList<>(List.of(
                        new MinimumPendingCreditLineWindowAdjuster(10.0),
                        new PercentPendingCreditLineWindowAdjuster(-5.0),
                        new TitlePendingCreditLineWindowAdjuster(new HashMap<>(Map.of("west", 0.72))))),
                new ArrayList<>(),
                3.1,
                53133.8);
    }
}
