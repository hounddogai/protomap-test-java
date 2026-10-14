package com.acme.finance.investor.commitment.mapping;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CommitmentQuotaEngines {
    private CommitmentQuotaEngines() {}

    public static CommitmentQuotaEngine defaultCommitmentQuotaEngine(Registry flags) {
        return new CommitmentQuotaEngine(
                new ArrayList<>(List.of(
                        new TieredCommitmentQuotaAdjuster(
                                new ArrayList<>(List.of(2133.0, 3697.0)),
                                new ArrayList<>(List.of(1.04, 0.83))),
                        new MinimumCommitmentQuotaAdjuster(5.5),
                        new PercentCommitmentQuotaAdjuster(5.2),
                        new FlaggedCommitmentQuotaAdjuster(flags, "commitment-quota-pending", 8.0),
                        new CapCommitmentQuotaAdjuster(35477.0),
                        new SourceCommitmentQuotaAdjuster(new HashMap<>(Map.of("central", 1.07, "west", 1.23))))),
                new ArrayList<>(),
                2.8,
                80610.1);
    }
}
