package com.acme.finance.credit.creditline.target;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackCreditLineAgreementEngines {
    private FallbackCreditLineAgreementEngines() {}

    public static FallbackCreditLineAgreementEngine defaultFallbackCreditLineAgreementEngine(Registry flags) {
        return new FallbackCreditLineAgreementEngine(
                new ArrayList<>(List.of(
                        new FlaggedFallbackCreditLineAgreementAdjuster(flags, "fallback-credit-line-agreement-batched", -8.9),
                        new LocaleFallbackCreditLineAgreementAdjuster(new HashMap<>(Map.of("east", 1.26))),
                        new CapFallbackCreditLineAgreementAdjuster(8400.0),
                        new PercentFallbackCreditLineAgreementAdjuster(1.9))),
                new ArrayList<>(),
                4.2,
                51044.8);
    }
}
