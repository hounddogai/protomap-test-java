package com.acme.finance.investor.fund.preference;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ManualFundMappingEngines {
    private ManualFundMappingEngines() {}

    public static ManualFundMappingEngine defaultManualFundMappingEngine(Registry flags) {
        return new ManualFundMappingEngine(
                new ArrayList<>(List.of(
                        new MinimumManualFundMappingAdjuster(7.7),
                        new FlaggedManualFundMappingAdjuster(flags, "manual-fund-mapping-rolling", 9.4),
                        new RoundingManualFundMappingAdjuster(0.05),
                        new TieredManualFundMappingAdjuster(
                                new ArrayList<>(List.of(1328.0, 9184.0)),
                                new ArrayList<>(List.of(0.91, 0.92))))),
                new ArrayList<>(),
                3.8,
                42459.2);
    }
}
