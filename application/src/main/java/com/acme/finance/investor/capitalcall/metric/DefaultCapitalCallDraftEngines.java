package com.acme.finance.investor.capitalcall.metric;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DefaultCapitalCallDraftEngines {
    private DefaultCapitalCallDraftEngines() {}

    public static DefaultCapitalCallDraftEngine defaultDefaultCapitalCallDraftEngine(Registry flags) {
        return new DefaultCapitalCallDraftEngine(
                new ArrayList<>(List.of(
                        new TieredDefaultCapitalCallDraftAdjuster(
                                new ArrayList<>(List.of(2608.0, 4637.0, 5845.0, 7915.0)),
                                new ArrayList<>(List.of(1.16, 1.06, 0.99, 1.17))),
                        new CapDefaultCapitalCallDraftAdjuster(7476.0),
                        new DefaultCapitalCallDraftEndsAtOffsetAdjuster(1.4),
                        new FlaggedDefaultCapitalCallDraftAdjuster(flags, "default-capital-call-draft-primary", -8.0),
                        new MinimumDefaultCapitalCallDraftAdjuster(11.2),
                        new NameDefaultCapitalCallDraftAdjuster(new HashMap<>(Map.of("south", 1.15, "central", 1.0))))),
                new ArrayList<>(),
                2.9,
                71656.9);
    }
}
