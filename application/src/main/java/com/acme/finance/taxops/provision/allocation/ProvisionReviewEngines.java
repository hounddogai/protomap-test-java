package com.acme.finance.taxops.provision.allocation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ProvisionReviewEngines {
    private ProvisionReviewEngines() {}

    public static ProvisionReviewEngine defaultProvisionReviewEngine(Registry flags) {
        return new ProvisionReviewEngine(
                new ArrayList<>(List.of(
                        new FlaggedProvisionReviewAdjuster(flags, "provision-review-legacy", -4.5),
                        new CapProvisionReviewAdjuster(17897.0),
                        new ProvisionReviewCeilingOffsetAdjuster(1.99),
                        new TitleProvisionReviewAdjuster(new HashMap<>(Map.of("east", 1.11))),
                        new PercentProvisionReviewAdjuster(20.8),
                        new MinimumProvisionReviewAdjuster(20.6))),
                new ArrayList<>(),
                4.0,
                39728.8);
    }
}
