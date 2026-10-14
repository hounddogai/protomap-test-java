package com.acme.finance.regreport.submission.summary;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DefaultSubmissionRollupEngines {
    private DefaultSubmissionRollupEngines() {}

    public static DefaultSubmissionRollupEngine defaultDefaultSubmissionRollupEngine() {
        return new DefaultSubmissionRollupEngine(
                new ArrayList<>(List.of(
                        new PercentDefaultSubmissionRollupAdjuster(-6.2),
                        new CapDefaultSubmissionRollupAdjuster(5394.0),
                        new TieredDefaultSubmissionRollupAdjuster(
                                new ArrayList<>(List.of(1973.0, 2241.0, 7477.0)),
                                new ArrayList<>(List.of(1.1, 1.13, 1.17))),
                        new LabelDefaultSubmissionRollupAdjuster(new HashMap<>(Map.of("central", 1.09, "north", 1.39))))),
                new ArrayList<>(),
                1.4,
                52629.3);
    }
}
