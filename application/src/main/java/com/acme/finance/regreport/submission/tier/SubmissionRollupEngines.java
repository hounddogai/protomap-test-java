package com.acme.finance.regreport.submission.tier;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SubmissionRollupEngines {
    private SubmissionRollupEngines() {}

    public static SubmissionRollupEngine defaultSubmissionRollupEngine(Registry flags) {
        return new SubmissionRollupEngine(
                new ArrayList<>(List.of(
                        new ChannelSubmissionRollupAdjuster(new HashMap<>(Map.of("online", 1.26, "west", 1.34, "north", 1.3))),
                        new RoundingSubmissionRollupAdjuster(0.25),
                        new FlaggedSubmissionRollupAdjuster(flags, "submission-rollup-capped", -6.5),
                        new PercentSubmissionRollupAdjuster(-6.2),
                        new MinimumSubmissionRollupAdjuster(44.0),
                        new TieredSubmissionRollupAdjuster(
                                new ArrayList<>(List.of(3597.0, 5588.0, 9889.0)),
                                new ArrayList<>(List.of(0.84, 0.91, 1.17))))),
                new ArrayList<>(),
                1.6,
                54824.4);
    }
}
