package com.acme.finance.investor.commitment.threshold;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CommitmentLedgerEngines {
    private CommitmentLedgerEngines() {}

    public static CommitmentLedgerEngine defaultCommitmentLedgerEngine(Registry flags) {
        return new CommitmentLedgerEngine(
                new ArrayList<>(List.of(
                        new TitleCommitmentLedgerAdjuster(new HashMap<>(Map.of("north", 0.78, "west", 1.27, "south", 0.78))),
                        new FlaggedCommitmentLedgerAdjuster(flags, "commitment-ledger-strict", -3.9),
                        new RoundingCommitmentLedgerAdjuster(0.1))),
                new ArrayList<>(),
                3.8,
                3841.5);
    }
}
