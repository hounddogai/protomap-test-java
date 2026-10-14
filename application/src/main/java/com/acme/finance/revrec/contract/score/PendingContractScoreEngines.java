package com.acme.finance.revrec.contract.score;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingContractScoreEngines {
    private PendingContractScoreEngines() {}

    public static PendingContractScoreEngine defaultPendingContractScoreEngine(Registry flags) {
        return new PendingContractScoreEngine(
                new ArrayList<>(List.of(
                        new TieredPendingContractScoreAdjuster(
                                new ArrayList<>(List.of(193.0, 5336.0)),
                                new ArrayList<>(List.of(1.08, 1.02))),
                        new PercentPendingContractScoreAdjuster(-18.8),
                        new TitlePendingContractScoreAdjuster(
                                new HashMap<>(Map.of("retail", 1.23, "online", 1.28, "west", 0.77))),
                        new CapPendingContractScoreAdjuster(23763.0),
                        new FlaggedPendingContractScoreAdjuster(flags, "pending-contract-score-manual", -7.1),
                        new MinimumPendingContractScoreAdjuster(9.1))),
                new ArrayList<>(),
                2.7,
                39887.2);
    }
}
