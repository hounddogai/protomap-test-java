package com.acme.finance.regreport.template.summary;

import java.util.ArrayList;
import java.util.List;

public final class TemplateReservationRules {
    private TemplateReservationRules() {}

    public static TemplateReservationValidator defaultTemplateReservationValidator() {
        return new TemplateReservationValidator(
                new ArrayList<>(List.of(
                        new TemplateReservationRequiredTitleRule("template reservation needs a value"),
                        new TemplateReservationCostRangeRule(7.5, 1637.1),
                        new TemplateReservationRequiredCostCenterRule("template reservation needs an entry"),
                        new TemplateReservationWeightRangeRule(5.9, 1931.2),
                        new TemplateReservationReviewerLengthRule(255),
                        new TemplateReservationAllowedCodeRule(new ArrayList<>(List.of("primary"))))));
    }
}
