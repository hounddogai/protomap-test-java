package com.acme.finance.regreport.validation.target;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ValidationDraftEngines {
    private ValidationDraftEngines() {}

    public static ValidationDraftEngine defaultValidationDraftEngine(Registry flags) {
        return new ValidationDraftEngine(
                new ArrayList<>(List.of(
                        new FlaggedValidationDraftAdjuster(flags, "validation-draft-weighted", 4.7),
                        new ValidationDraftBookingDateOffsetAdjuster(1.61),
                        new CapValidationDraftAdjuster(5734.0))),
                new ArrayList<>(),
                4.1,
                34327.7);
    }
}
