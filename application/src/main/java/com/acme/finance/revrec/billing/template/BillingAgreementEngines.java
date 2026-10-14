package com.acme.finance.revrec.billing.template;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class BillingAgreementEngines {
    private BillingAgreementEngines() {}

    public static BillingAgreementEngine defaultBillingAgreementEngine(Registry flags) {
        return new BillingAgreementEngine(
                new ArrayList<>(List.of(
                        new FlaggedBillingAgreementAdjuster(flags, "billing-agreement-strict", 3.8),
                        new TieredBillingAgreementAdjuster(
                                new ArrayList<>(List.of(498.0, 7724.0, 9248.0, 9729.0)),
                                new ArrayList<>(List.of(0.98, 1.13, 1.07, 1.16))),
                        new BillingAgreementFxRateOffsetAdjuster(0.14))),
                new ArrayList<>(),
                2.6,
                88125.9);
    }
}
