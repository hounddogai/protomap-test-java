package com.acme.finance.spendctl.receipt.rollingreceiptquota;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackReceiptQuotaEngines {
    private FallbackReceiptQuotaEngines() {}

    public static FallbackReceiptQuotaEngine defaultFallbackReceiptQuotaEngine(Registry flags) {
        return new FallbackReceiptQuotaEngine(
                new ArrayList<>(List.of(
                        new FlaggedFallbackReceiptQuotaAdjuster(flags, "fallback-receipt-quota-manual", -7.7),
                        new CountryFallbackReceiptQuotaAdjuster(new HashMap<>(Map.of("north", 1.16, "east", 1.02))),
                        new RoundingFallbackReceiptQuotaAdjuster(0.05),
                        new CapFallbackReceiptQuotaAdjuster(42244.0))),
                new ArrayList<>(),
                3.4,
                92134.1);
    }
}
