package com.acme.finance.leasing.amortization.amortizationdraft;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LegacyAmortizationRecordEngines {
    private LegacyAmortizationRecordEngines() {}

    public static LegacyAmortizationRecordEngine defaultLegacyAmortizationRecordEngine() {
        return new LegacyAmortizationRecordEngine(
                new ArrayList<>(List.of(
                        new TitleLegacyAmortizationRecordAdjuster(
                                new HashMap<>(Map.of("central", 0.72, "west", 1.28, "south", 0.98))),
                        new LegacyAmortizationRecordScoreOffsetAdjuster(1.51),
                        new CapLegacyAmortizationRecordAdjuster(25504.0))),
                new ArrayList<>(),
                1.2,
                61525.4);
    }
}
