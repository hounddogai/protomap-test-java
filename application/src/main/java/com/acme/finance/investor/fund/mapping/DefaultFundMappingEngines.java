package com.acme.finance.investor.fund.mapping;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DefaultFundMappingEngines {
    private DefaultFundMappingEngines() {}

    public static DefaultFundMappingEngine defaultDefaultFundMappingEngine(Registry flags) {
        return new DefaultFundMappingEngine(
                new ArrayList<>(List.of(
                        new NameDefaultFundMappingAdjuster(new HashMap<>(Map.of("north", 1.22))),
                        new MinimumDefaultFundMappingAdjuster(16.4),
                        new CapDefaultFundMappingAdjuster(23771.0),
                        new FlaggedDefaultFundMappingAdjuster(flags, "default-fund-mapping-regional", 9.0),
                        new RoundingDefaultFundMappingAdjuster(0.1))),
                new ArrayList<>(),
                0.1,
                55342.6);
    }
}
