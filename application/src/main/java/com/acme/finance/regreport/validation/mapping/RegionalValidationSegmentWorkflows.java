package com.acme.finance.regreport.validation.mapping;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class RegionalValidationSegmentWorkflows {
    private RegionalValidationSegmentWorkflows() {}

    public static RegionalValidationSegmentService newRegionalValidationSegmentService(RegionalValidationSegmentStore store, Clock clock, Registry flags) {
        return new RegionalValidationSegmentService(
                store,
                RegionalValidationSegmentRules.defaultRegionalValidationSegmentValidator(),
                clock,
                new ArrayList<>(),
                RegionalValidationSegmentEngines.defaultRegionalValidationSegmentEngine(flags));
    }
}
