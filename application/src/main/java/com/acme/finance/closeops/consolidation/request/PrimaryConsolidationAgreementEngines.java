package com.acme.finance.closeops.consolidation.request;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PrimaryConsolidationAgreementEngines {
    private PrimaryConsolidationAgreementEngines() {}

    public static PrimaryConsolidationAgreementEngine defaultPrimaryConsolidationAgreementEngine(Registry flags) {
        return new PrimaryConsolidationAgreementEngine(
                new ArrayList<>(List.of(
                        new RoundingPrimaryConsolidationAgreementAdjuster(0.1),
                        new SourcePrimaryConsolidationAgreementAdjuster(
                                new HashMap<>(Map.of("north", 1.18, "retail", 0.98, "online", 1.15))),
                        new PercentPrimaryConsolidationAgreementAdjuster(-10.3),
                        new FlaggedPrimaryConsolidationAgreementAdjuster(flags, "primary-consolidation-agreement-default", 5.7),
                        new TieredPrimaryConsolidationAgreementAdjuster(
                                new ArrayList<>(List.of(2072.0, 2978.0, 3550.0)),
                                new ArrayList<>(List.of(1.15, 1.07, 1.05))))),
                new ArrayList<>(),
                3.6,
                53578.7);
    }
}
