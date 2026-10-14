package com.acme.finance.taxops.filing.recorditem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TieredFilingAgreementEngines {
    private TieredFilingAgreementEngines() {}

    public static TieredFilingAgreementEngine defaultTieredFilingAgreementEngine() {
        return new TieredFilingAgreementEngine(
                new ArrayList<>(List.of(
                        new RoundingTieredFilingAgreementAdjuster(0.5),
                        new TieredTieredFilingAgreementAdjuster(
                                new ArrayList<>(List.of(4628.0, 4738.0, 4865.0, 9400.0)),
                                new ArrayList<>(List.of(0.84, 1.13, 1.01, 0.89))),
                        new PercentTieredFilingAgreementAdjuster(19.1),
                        new MinimumTieredFilingAgreementAdjuster(39.0),
                        new TieredFilingAgreementValueDateOffsetAdjuster(0.95),
                        new NameTieredFilingAgreementAdjuster(new HashMap<>(Map.of("central", 1.01))))),
                new ArrayList<>(),
                2.6,
                95838.2);
    }
}
