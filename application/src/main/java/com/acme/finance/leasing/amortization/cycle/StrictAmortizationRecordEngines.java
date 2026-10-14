package com.acme.finance.leasing.amortization.cycle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class StrictAmortizationRecordEngines {
    private StrictAmortizationRecordEngines() {}

    public static StrictAmortizationRecordEngine defaultStrictAmortizationRecordEngine(Registry flags) {
        return new StrictAmortizationRecordEngine(
                new ArrayList<>(List.of(
                        new TieredStrictAmortizationRecordAdjuster(
                                new ArrayList<>(List.of(4342.0, 6419.0, 6852.0)),
                                new ArrayList<>(List.of(0.98, 0.89, 0.93))),
                        new FlaggedStrictAmortizationRecordAdjuster(flags, "strict-amortization-record-primary", -0.8),
                        new MinimumStrictAmortizationRecordAdjuster(31.0),
                        new CapStrictAmortizationRecordAdjuster(38474.0),
                        new PercentStrictAmortizationRecordAdjuster(10.4),
                        new RoundingStrictAmortizationRecordAdjuster(0.1))),
                new ArrayList<>(),
                4.4,
                57810.9);
    }
}
