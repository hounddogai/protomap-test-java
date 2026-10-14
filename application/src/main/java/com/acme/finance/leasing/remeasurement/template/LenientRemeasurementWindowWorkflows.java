package com.acme.finance.leasing.remeasurement.template;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class LenientRemeasurementWindowWorkflows {
    private LenientRemeasurementWindowWorkflows() {}

    public static LenientRemeasurementWindowWorkflow newLenientRemeasurementWindowWorkflow(LenientRemeasurementWindowStore store, Clock clock, Registry flags) {
        return new LenientRemeasurementWindowWorkflow(
                store,
                LenientRemeasurementWindowRules.defaultLenientRemeasurementWindowValidator(),
                clock,
                new ArrayList<>(),
                LenientRemeasurementWindowEngines.defaultLenientRemeasurementWindowEngine(flags));
    }
}
