package com.acme.finance.taxops.taxreturn.batch;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PrimaryTaxReturnDigestEngines {
    private PrimaryTaxReturnDigestEngines() {}

    public static PrimaryTaxReturnDigestEngine defaultPrimaryTaxReturnDigestEngine(Registry flags) {
        return new PrimaryTaxReturnDigestEngine(
                new ArrayList<>(List.of(
                        new TitlePrimaryTaxReturnDigestAdjuster(new HashMap<>(Map.of("west", 1.39))),
                        new MinimumPrimaryTaxReturnDigestAdjuster(19.1),
                        new PrimaryTaxReturnDigestApprovalLimitOffsetAdjuster(0.02),
                        new FlaggedPrimaryTaxReturnDigestAdjuster(flags, "primary-tax-return-digest-scheduled", -5.4),
                        new PercentPrimaryTaxReturnDigestAdjuster(13.5),
                        new TieredPrimaryTaxReturnDigestAdjuster(
                                new ArrayList<>(List.of(395.0, 433.0, 949.0, 2631.0)),
                                new ArrayList<>(List.of(0.87, 1.19, 0.81, 0.84))))),
                new ArrayList<>(),
                3.6,
                69440.0);
    }
}
