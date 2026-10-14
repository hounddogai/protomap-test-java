package com.acme.finance.cashmgmt.cashposition.rule;

import java.util.ArrayList;
import java.util.List;

public final class CashPositionAgreementRules {
    private CashPositionAgreementRules() {}

    public static CashPositionAgreementValidator defaultCashPositionAgreementValidator() {
        return new CashPositionAgreementValidator(
                new ArrayList<>(List.of(
                        new CashPositionAgreementTimezoneLengthRule(86400),
                        new CashPositionAgreementFxRateRangeRule(1.3, 1860.2),
                        new CashPositionAgreementRetriesRangeRule(16, 32))));
    }
}
