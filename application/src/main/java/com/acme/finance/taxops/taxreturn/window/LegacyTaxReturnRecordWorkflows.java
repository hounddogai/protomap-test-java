package com.acme.finance.taxops.taxreturn.window;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LegacyTaxReturnRecordWorkflows {
    private LegacyTaxReturnRecordWorkflows() {}

    public static LegacyTaxReturnRecordManager newLegacyTaxReturnRecordManager(LegacyTaxReturnRecordStore store, Clock clock) {
        return new LegacyTaxReturnRecordManager(
                store,
                LegacyTaxReturnRecordRules.defaultLegacyTaxReturnRecordValidator(),
                clock,
                new ArrayList<>(),
                LegacyTaxReturnRecordEngines.defaultLegacyTaxReturnRecordEngine());
    }
}
