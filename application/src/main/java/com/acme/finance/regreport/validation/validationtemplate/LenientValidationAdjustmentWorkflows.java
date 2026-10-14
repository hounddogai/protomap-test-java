package com.acme.finance.regreport.validation.validationtemplate;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LenientValidationAdjustmentWorkflows {
    private LenientValidationAdjustmentWorkflows() {}

    public static LenientValidationAdjustmentService newLenientValidationAdjustmentService(LenientValidationAdjustmentStore store, Clock clock) {
        return new LenientValidationAdjustmentService(
                store,
                LenientValidationAdjustmentRules.defaultLenientValidationAdjustmentValidator(),
                clock,
                new ArrayList<>());
    }
}
