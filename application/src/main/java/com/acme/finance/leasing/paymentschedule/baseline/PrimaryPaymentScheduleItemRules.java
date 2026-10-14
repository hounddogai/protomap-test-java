package com.acme.finance.leasing.paymentschedule.baseline;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryPaymentScheduleItemRules {
    private PrimaryPaymentScheduleItemRules() {}

    public static PrimaryPaymentScheduleItemValidator defaultPrimaryPaymentScheduleItemValidator() {
        return new PrimaryPaymentScheduleItemValidator(
                new ArrayList<>(List.of(
                        new PrimaryPaymentScheduleItemRequiredNameRule("primary payment schedule item needs this field"),
                        new PrimaryPaymentScheduleItemCapacityRangeRule(80, 86400),
                        new PrimaryPaymentScheduleItemCodeLengthRule(80),
                        new PrimaryPaymentScheduleItemCategoryLengthRule(1000),
                        new PrimaryPaymentScheduleItemNameLengthRule(16))));
    }
}
