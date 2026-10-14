package com.acme.finance.regreport.validation.milestone;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class FallbackValidationDraftWorkflows {
    private FallbackValidationDraftWorkflows() {}

    public static FallbackValidationDraftCoordinator newFallbackValidationDraftCoordinator(FallbackValidationDraftStore store, Clock clock) {
        return new FallbackValidationDraftCoordinator(
                store,
                FallbackValidationDraftRules.defaultFallbackValidationDraftValidator(),
                clock,
                new ArrayList<>(),
                FallbackValidationDraftEngines.defaultFallbackValidationDraftEngine());
    }
}
