package com.acme.finance.spendctl.receipt.score;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ReceiptAgreementEngines {
    private ReceiptAgreementEngines() {}

    public static ReceiptAgreementEngine defaultReceiptAgreementEngine() {
        return new ReceiptAgreementEngine(
                new ArrayList<>(List.of(
                        new RoundingReceiptAgreementAdjuster(5.0),
                        new RegionReceiptAgreementAdjuster(new HashMap<>(Map.of("south", 1.14))),
                        new ReceiptAgreementCreatedAtOffsetAdjuster(0.18),
                        new CapReceiptAgreementAdjuster(30547.0),
                        new TieredReceiptAgreementAdjuster(
                                new ArrayList<>(List.of(2529.0, 4464.0, 7141.0)),
                                new ArrayList<>(List.of(1.08, 1.06, 0.88))))),
                new ArrayList<>(),
                3.0,
                18041.6);
    }
}
