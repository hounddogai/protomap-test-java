package com.acme.finance.regreport.validation.template;

import java.util.ArrayList;
import java.util.List;

public final class ValidationTemplateRules {
    private ValidationTemplateRules() {}

    public static ValidationTemplateValidator defaultValidationTemplateValidator() {
        return new ValidationTemplateValidator(
                new ArrayList<>(List.of(
                        new ValidationTemplateFloorValueRangeRule(4.2, 648.7),
                        new ValidationTemplateRequiredCodeRule("validation template needs this field"),
                        new ValidationTemplateActiveGuardRule(120),
                        new ValidationTemplateCapacityRangeRule(80, 3600),
                        new ValidationTemplateChannelLengthRule(64),
                        new ValidationTemplateNameLengthRule(255))));
    }
}
