package com.acme.finance.leasing.remeasurement.plan;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class LenientRemeasurementLedgerWorkflows {
    private LenientRemeasurementLedgerWorkflows() {}

    public static LenientRemeasurementLedgerCoordinator newLenientRemeasurementLedgerCoordinator(LenientRemeasurementLedgerStore store, Clock clock, Registry flags) {
        return new LenientRemeasurementLedgerCoordinator(
                store,
                LenientRemeasurementLedgerRules.defaultLenientRemeasurementLedgerValidator(),
                clock,
                new ArrayList<>(),
                LenientRemeasurementLedgerEngines.defaultLenientRemeasurementLedgerEngine(flags));
    }
}
