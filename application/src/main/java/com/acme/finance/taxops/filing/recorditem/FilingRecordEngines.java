package com.acme.finance.taxops.filing.recorditem;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class FilingRecordEngines {
    private FilingRecordEngines() {}

    public static FilingRecordEngine defaultFilingRecordEngine(Registry flags) {
        return new FilingRecordEngine(
                new ArrayList<>(List.of(
                        new PercentFilingRecordAdjuster(16.4),
                        new FilingRecordBookingDateOffsetAdjuster(0.64),
                        new FlaggedFilingRecordAdjuster(flags, "filing-record-legacy", -7.8),
                        new TieredFilingRecordAdjuster(
                                new ArrayList<>(List.of(7561.0, 8026.0, 8921.0)),
                                new ArrayList<>(List.of(1.09, 1.05, 1.0))),
                        new MinimumFilingRecordAdjuster(29.4))),
                new ArrayList<>(),
                1.7,
                80011.3);
    }
}
