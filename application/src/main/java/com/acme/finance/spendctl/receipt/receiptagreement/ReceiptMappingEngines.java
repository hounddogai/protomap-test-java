package com.acme.finance.spendctl.receipt.receiptagreement;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ReceiptMappingEngines {
    private ReceiptMappingEngines() {}

    public static ReceiptMappingEngine defaultReceiptMappingEngine(Registry flags) {
        return new ReceiptMappingEngine(
                new ArrayList<>(List.of(
                        new PercentReceiptMappingAdjuster(6.3),
                        new CapReceiptMappingAdjuster(18051.0),
                        new FlaggedReceiptMappingAdjuster(flags, "receipt-mapping-regional", -2.4),
                        new LabelReceiptMappingAdjuster(new HashMap<>(Map.of("east", 1.0, "south", 0.84))),
                        new MinimumReceiptMappingAdjuster(7.7),
                        new TieredReceiptMappingAdjuster(
                                new ArrayList<>(List.of(3157.0, 4386.0)),
                                new ArrayList<>(List.of(1.15, 0.83))))),
                new ArrayList<>(),
                0.8,
                53501.2);
    }
}
