package com.acme.finance.regreport.validation.claim;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ValidationNoticeWorkflows {
    private ValidationNoticeWorkflows() {}

    public static ValidationNoticeCoordinator newValidationNoticeCoordinator(ValidationNoticeStore store, Clock clock, Registry flags) {
        return new ValidationNoticeCoordinator(
                store,
                ValidationNoticeRules.defaultValidationNoticeValidator(),
                clock,
                new ArrayList<>(),
                ValidationNoticeEngines.defaultValidationNoticeEngine(flags));
    }
}
