package com.acme.finance.spendctl.spendlimit.bundle;

import java.util.ArrayList;
import java.util.List;

public final class DefaultSpendLimitClaimRules {
    private DefaultSpendLimitClaimRules() {}

    public static DefaultSpendLimitClaimValidator defaultDefaultSpendLimitClaimValidator() {
        return new DefaultSpendLimitClaimValidator(
                new ArrayList<>(List.of(
                        new DefaultSpendLimitClaimRequiredTimezoneRule("default spend limit claim needs an entry"),
                        new DefaultSpendLimitClaimCodeLengthRule(3600),
                        new DefaultSpendLimitClaimCapacityRangeRule(16, 64),
                        new DefaultSpendLimitClaimRequiredInvoiceRefRule("default spend limit claim needs this field"),
                        new DefaultSpendLimitClaimLabelLengthRule(64),
                        new DefaultSpendLimitClaimInvoiceRefLengthRule(64))));
    }
}
