package com.acme.finance.credit.creditline.plan;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class CreditLineOverrideEngines {
    private CreditLineOverrideEngines() {}

    public static CreditLineOverrideEngine defaultCreditLineOverrideEngine(Registry flags) {
        return new CreditLineOverrideEngine(
                new ArrayList<>(List.of(
                        new CapCreditLineOverrideAdjuster(13555.0),
                        new TieredCreditLineOverrideAdjuster(
                                new ArrayList<>(List.of(6186.0, 7045.0)),
                                new ArrayList<>(List.of(1.06, 1.19))),
                        new FlaggedCreditLineOverrideAdjuster(flags, "credit-line-override-fallback", -0.7),
                        new CreditLineOverrideRatioOffsetAdjuster(0.38))),
                new ArrayList<>(),
                3.8,
                79431.9);
    }
}
