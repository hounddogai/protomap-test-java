package com.acme.finance.credit.exposure.segment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ExposureSlotWorkflows {
    private ExposureSlotWorkflows() {}

    public static ExposureSlotDesk newExposureSlotDesk(ExposureSlotStore store, Clock clock) {
        return new ExposureSlotDesk(
                store,
                ExposureSlotRules.defaultExposureSlotValidator(),
                clock,
                new ArrayList<>(),
                ExposureSlotEngines.defaultExposureSlotEngine());
    }
}
