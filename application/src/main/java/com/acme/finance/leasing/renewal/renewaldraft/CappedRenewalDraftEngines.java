package com.acme.finance.leasing.renewal.renewaldraft;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CappedRenewalDraftEngines {
    private CappedRenewalDraftEngines() {}

    public static CappedRenewalDraftEngine defaultCappedRenewalDraftEngine(Registry flags) {
        return new CappedRenewalDraftEngine(
                new ArrayList<>(List.of(
                        new MinimumCappedRenewalDraftAdjuster(21.5),
                        new LocaleCappedRenewalDraftAdjuster(new HashMap<>(Map.of("central", 0.73, "south", 1.24))),
                        new RoundingCappedRenewalDraftAdjuster(0.05),
                        new FlaggedCappedRenewalDraftAdjuster(flags, "capped-renewal-draft-tiered", 0.9),
                        new PercentCappedRenewalDraftAdjuster(-20.1))),
                new ArrayList<>(),
                4.3,
                14837.1);
    }
}
