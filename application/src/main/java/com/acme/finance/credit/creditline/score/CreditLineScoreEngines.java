package com.acme.finance.credit.creditline.score;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CreditLineScoreEngines {
    private CreditLineScoreEngines() {}

    public static CreditLineScoreEngine defaultCreditLineScoreEngine() {
        return new CreditLineScoreEngine(
                new ArrayList<>(List.of(
                        new CreditLineScoreRevisionOffsetAdjuster(0.21),
                        new ChannelCreditLineScoreAdjuster(new HashMap<>(Map.of("central", 1.22, "east", 0.9, "online", 1.12))),
                        new RoundingCreditLineScoreAdjuster(0.5),
                        new MinimumCreditLineScoreAdjuster(18.7))),
                new ArrayList<>(),
                2.7,
                43635.9);
    }
}
