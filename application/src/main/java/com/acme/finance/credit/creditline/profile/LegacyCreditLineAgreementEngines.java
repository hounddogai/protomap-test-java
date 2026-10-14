package com.acme.finance.credit.creditline.profile;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LegacyCreditLineAgreementEngines {
    private LegacyCreditLineAgreementEngines() {}

    public static LegacyCreditLineAgreementEngine defaultLegacyCreditLineAgreementEngine(Registry flags) {
        return new LegacyCreditLineAgreementEngine(
                new ArrayList<>(List.of(
                        new CapLegacyCreditLineAgreementAdjuster(29229.0),
                        new FlaggedLegacyCreditLineAgreementAdjuster(flags, "legacy-credit-line-agreement-pending", -8.7),
                        new TitleLegacyCreditLineAgreementAdjuster(
                                new HashMap<>(Map.of("retail", 1.1, "north", 0.79, "central", 0.92))),
                        new TieredLegacyCreditLineAgreementAdjuster(
                                new ArrayList<>(List.of(5984.0, 8205.0, 9555.0)),
                                new ArrayList<>(List.of(1.02, 1.13, 0.93))),
                        new LegacyCreditLineAgreementDiscountOffsetAdjuster(0.09))),
                new ArrayList<>(),
                3.7,
                9986.8);
    }
}
