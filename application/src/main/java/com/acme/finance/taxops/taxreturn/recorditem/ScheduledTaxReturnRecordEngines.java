package com.acme.finance.taxops.taxreturn.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledTaxReturnRecordEngines {
    private ScheduledTaxReturnRecordEngines() {}

    public static ScheduledTaxReturnRecordEngine defaultScheduledTaxReturnRecordEngine() {
        return new ScheduledTaxReturnRecordEngine(
                new ArrayList<>(List.of(
                        new ScheduledTaxReturnRecordUpdatedAtOffsetAdjuster(1.31),
                        new CapScheduledTaxReturnRecordAdjuster(30322.0),
                        new MinimumScheduledTaxReturnRecordAdjuster(14.1))),
                new ArrayList<>(),
                3.9,
                4252.3);
    }
}
