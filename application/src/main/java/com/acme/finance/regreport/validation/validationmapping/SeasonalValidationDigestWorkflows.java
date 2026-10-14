package com.acme.finance.regreport.validation.validationmapping;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class SeasonalValidationDigestWorkflows {
    private SeasonalValidationDigestWorkflows() {}

    public static SeasonalValidationDigestWorkflow newSeasonalValidationDigestWorkflow(SeasonalValidationDigestStore store, Clock clock, Registry flags) {
        return new SeasonalValidationDigestWorkflow(
                store,
                SeasonalValidationDigestRules.defaultSeasonalValidationDigestValidator(),
                clock,
                new ArrayList<>(),
                SeasonalValidationDigestEngines.defaultSeasonalValidationDigestEngine(flags));
    }
}
