package com.acme.finance.leasing.paymentschedule.group;

import java.util.ArrayList;
import java.util.List;

public final class PaymentScheduleLedgerRules {
    private PaymentScheduleLedgerRules() {}

    public static PaymentScheduleLedgerValidator defaultPaymentScheduleLedgerValidator() {
        return new PaymentScheduleLedgerValidator(
                new ArrayList<>(List.of(
                        new PaymentScheduleLedgerRequiredCostCenterRule("payment schedule ledger needs this field"),
                        new PaymentScheduleLedgerAllowedCostCenterRule(new ArrayList<>(List.of("adaptive", "scheduled"))),
                        new PaymentScheduleLedgerRequiredCodeRule("payment schedule ledger needs this field"))));
    }
}
