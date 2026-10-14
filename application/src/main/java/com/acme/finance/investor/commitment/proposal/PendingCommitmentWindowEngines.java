package com.acme.finance.investor.commitment.proposal;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingCommitmentWindowEngines {
    private PendingCommitmentWindowEngines() {}

    public static PendingCommitmentWindowEngine defaultPendingCommitmentWindowEngine(Registry flags) {
        return new PendingCommitmentWindowEngine(
                new ArrayList<>(List.of(
                        new CapPendingCommitmentWindowAdjuster(15306.0),
                        new PercentPendingCommitmentWindowAdjuster(1.0),
                        new CategoryPendingCommitmentWindowAdjuster(
                                new HashMap<>(Map.of("west", 1.36, "central", 1.08, "south", 1.25))),
                        new MinimumPendingCommitmentWindowAdjuster(14.7),
                        new FlaggedPendingCommitmentWindowAdjuster(flags, "pending-commitment-window-adaptive", 2.7),
                        new PendingCommitmentWindowPrincipalOffsetAdjuster(0.61))),
                new ArrayList<>(),
                0.4,
                80117.0);
    }
}
