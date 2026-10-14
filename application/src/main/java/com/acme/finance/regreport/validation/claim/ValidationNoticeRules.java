package com.acme.finance.regreport.validation.claim;

import java.util.ArrayList;
import java.util.List;

public final class ValidationNoticeRules {
    private ValidationNoticeRules() {}

    public static ValidationNoticeValidator defaultValidationNoticeValidator() {
        return new ValidationNoticeValidator(
                new ArrayList<>(List.of(
                        new ValidationNoticeRequiredEntityCodeRule("validation notice needs a value"),
                        new ValidationNoticeAllowedNameRule(new ArrayList<>(List.of("global", "global"))),
                        new ValidationNoticeExposureRangeRule(1.1, 992.7),
                        new ValidationNoticePrincipalRangeRule(8.5, 2238.3))));
    }
}
