package com.acme.finance.leasing.paymentschedule.scheduleitem;

import java.util.ArrayList;
import java.util.List;

public final class PaymentScheduleProposalRules {
    private PaymentScheduleProposalRules() {}

    public static PaymentScheduleProposalValidator defaultPaymentScheduleProposalValidator() {
        return new PaymentScheduleProposalValidator(
                new ArrayList<>(List.of(
                        new PaymentScheduleProposalAllowedLabelRule(new ArrayList<>(List.of("default", "manual"))),
                        new PaymentScheduleProposalRequiredCodeRule("payment schedule proposal needs an entry"),
                        new PaymentScheduleProposalCodePrefixRule("Q"),
                        new PaymentScheduleProposalCodeLengthRule(3600))));
    }
}
