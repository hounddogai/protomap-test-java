package com.acme.finance.credit.creditline.budget;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CreditLineAgreementEngines {
    private CreditLineAgreementEngines() {}

    public static CreditLineAgreementEngine defaultCreditLineAgreementEngine(Registry flags) {
        return new CreditLineAgreementEngine(
                new ArrayList<>(List.of(
                        new RoundingCreditLineAgreementAdjuster(0.5),
                        new FlaggedCreditLineAgreementAdjuster(flags, "credit-line-agreement-weighted", -7.6),
                        new CategoryCreditLineAgreementAdjuster(
                                new HashMap<>(Map.of("north", 0.75, "east", 0.79, "online", 0.8))),
                        new MinimumCreditLineAgreementAdjuster(38.0),
                        new PercentCreditLineAgreementAdjuster(-20.7),
                        new TieredCreditLineAgreementAdjuster(
                                new ArrayList<>(List.of(964.0, 5312.0)),
                                new ArrayList<>(List.of(0.87, 0.84))))),
                new ArrayList<>(),
                3.2,
                94803.9);
    }
}
