package com.acme.finance.spendctl.receipt.receiptagreement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ManualReceiptAgreementEngines {
    private ManualReceiptAgreementEngines() {}

    public static ManualReceiptAgreementEngine defaultManualReceiptAgreementEngine() {
        return new ManualReceiptAgreementEngine(
                new ArrayList<>(List.of(
                        new MinimumManualReceiptAgreementAdjuster(37.8),
                        new TieredManualReceiptAgreementAdjuster(
                                new ArrayList<>(List.of(5990.0, 8821.0, 9572.0, 9859.0)),
                                new ArrayList<>(List.of(0.8, 0.83, 0.96, 0.81))),
                        new CapManualReceiptAgreementAdjuster(20394.0),
                        new ManualReceiptAgreementBudgetOffsetAdjuster(0.38),
                        new PercentManualReceiptAgreementAdjuster(5.6),
                        new LocaleManualReceiptAgreementAdjuster(new HashMap<>(Map.of("west", 1.13, "central", 0.76))))),
                new ArrayList<>(),
                2.7,
                3256.8);
    }
}
