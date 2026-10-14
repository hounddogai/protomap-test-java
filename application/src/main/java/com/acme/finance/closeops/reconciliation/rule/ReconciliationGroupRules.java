package com.acme.finance.closeops.reconciliation.rule;

import java.util.ArrayList;
import java.util.List;

public final class ReconciliationGroupRules {
    private ReconciliationGroupRules() {}

    public static ReconciliationGroupValidator defaultReconciliationGroupValidator() {
        return new ReconciliationGroupValidator(
                new ArrayList<>(List.of(
                        new ReconciliationGroupSequenceRangeRule(80, 255),
                        new ReconciliationGroupCodePrefixRule("OPS"),
                        new ReconciliationGroupFiscalPeriodLengthRule(3600),
                        new ReconciliationGroupRequiredLabelRule("reconciliation group needs an entry"),
                        new ReconciliationGroupCodeLengthRule(86400),
                        new ReconciliationGroupLimitRangeRule(32, 64))));
    }
}
