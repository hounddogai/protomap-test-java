package com.acme.finance.regreport.validation.proposal;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ValidationEntryWorkflows {
    private ValidationEntryWorkflows() {}

    public static ValidationEntryDesk newValidationEntryDesk(ValidationEntryStore store, Clock clock, Registry flags) {
        return new ValidationEntryDesk(
                store,
                ValidationEntryRules.defaultValidationEntryValidator(),
                clock,
                new ArrayList<>(),
                ValidationEntryEngines.defaultValidationEntryEngine(flags));
    }
}
