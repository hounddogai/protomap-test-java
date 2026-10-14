package com.acme.finance.revrec.contract.baseline;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackContractExceptionEngines {
    private FallbackContractExceptionEngines() {}

    public static FallbackContractExceptionEngine defaultFallbackContractExceptionEngine(Registry flags) {
        return new FallbackContractExceptionEngine(
                new ArrayList<>(List.of(
                        new RegionFallbackContractExceptionAdjuster(new HashMap<>(Map.of("north", 0.97, "retail", 0.87))),
                        new MinimumFallbackContractExceptionAdjuster(16.3),
                        new FlaggedFallbackContractExceptionAdjuster(flags, "fallback-contract-exception-lenient", -5.5),
                        new FallbackContractExceptionRetriesOffsetAdjuster(1.19),
                        new CapFallbackContractExceptionAdjuster(17633.0),
                        new TieredFallbackContractExceptionAdjuster(
                                new ArrayList<>(List.of(299.0, 5707.0, 6068.0, 6317.0)),
                                new ArrayList<>(List.of(1.03, 0.83, 0.87, 0.98))))),
                new ArrayList<>(),
                4.7,
                13642.6);
    }
}
