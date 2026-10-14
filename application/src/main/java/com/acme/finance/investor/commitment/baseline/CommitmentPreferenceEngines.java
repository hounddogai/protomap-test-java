package com.acme.finance.investor.commitment.baseline;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CommitmentPreferenceEngines {
    private CommitmentPreferenceEngines() {}

    public static CommitmentPreferenceEngine defaultCommitmentPreferenceEngine(Registry flags) {
        return new CommitmentPreferenceEngine(
                new ArrayList<>(List.of(
                        new MinimumCommitmentPreferenceAdjuster(16.7),
                        new FlaggedCommitmentPreferenceAdjuster(flags, "commitment-preference-lenient", -3.3),
                        new PercentCommitmentPreferenceAdjuster(-2.9),
                        new TitleCommitmentPreferenceAdjuster(
                                new HashMap<>(Map.of("north", 1.08, "retail", 1.36, "central", 1.25))),
                        new CapCommitmentPreferenceAdjuster(25332.0),
                        new CommitmentPreferenceDurationMinutesOffsetAdjuster(0.5))),
                new ArrayList<>(),
                0.8,
                56771.1);
    }
}
