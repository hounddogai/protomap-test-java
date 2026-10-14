package com.acme.finance.taxops.provision.provisionexception;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RegionalProvisionReviewEngines {
    private RegionalProvisionReviewEngines() {}

    public static RegionalProvisionReviewEngine defaultRegionalProvisionReviewEngine() {
        return new RegionalProvisionReviewEngine(
                new ArrayList<>(List.of(
                        new LabelRegionalProvisionReviewAdjuster(new HashMap<>(Map.of("west", 0.83, "retail", 0.84))),
                        new CapRegionalProvisionReviewAdjuster(20398.0),
                        new MinimumRegionalProvisionReviewAdjuster(44.5),
                        new RoundingRegionalProvisionReviewAdjuster(0.5))),
                new ArrayList<>(),
                1.9,
                17096.0);
    }
}
