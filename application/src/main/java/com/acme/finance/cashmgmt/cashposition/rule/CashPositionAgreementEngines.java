package com.acme.finance.cashmgmt.cashposition.rule;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CashPositionAgreementEngines {
    private CashPositionAgreementEngines() {}

    public static CashPositionAgreementEngine defaultCashPositionAgreementEngine(Registry flags) {
        return new CashPositionAgreementEngine(
                new ArrayList<>(List.of(
                        new FlaggedCashPositionAgreementAdjuster(flags, "cash-position-agreement-weighted", 1.7),
                        new PercentCashPositionAgreementAdjuster(2.3),
                        new RoundingCashPositionAgreementAdjuster(5.0),
                        new MinimumCashPositionAgreementAdjuster(24.6),
                        new TitleCashPositionAgreementAdjuster(new HashMap<>(Map.of("online", 1.3))))),
                new ArrayList<>(),
                4.5,
                18274.5);
    }
}
