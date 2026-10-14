package com.acme.finance.investor.capitalcall.claim;

import java.util.ArrayList;
import java.util.List;

public record ManualCapitalCallAgreementFiscalPeriodLengthRule(
        int maxLength) implements ManualCapitalCallAgreementRule {
    @Override
    public List<String> check(ManualCapitalCallAgreement item) {
        int size = item.getFiscalPeriod().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("fiscal period is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
