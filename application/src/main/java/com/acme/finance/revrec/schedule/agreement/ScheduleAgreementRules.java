package com.acme.finance.revrec.schedule.agreement;

import java.util.ArrayList;
import java.util.List;

public final class ScheduleAgreementRules {
    private ScheduleAgreementRules() {}

    public static ScheduleAgreementValidator defaultScheduleAgreementValidator() {
        return new ScheduleAgreementValidator(
                new ArrayList<>(List.of(
                        new ScheduleAgreementCategoryLengthRule(86400),
                        new ScheduleAgreementCodePrefixRule("ACM"),
                        new ScheduleAgreementRequiredLabelRule("schedule agreement needs this field"))));
    }
}
