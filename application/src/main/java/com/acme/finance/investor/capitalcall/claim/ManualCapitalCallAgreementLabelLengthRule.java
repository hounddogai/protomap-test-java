package com.acme.finance.investor.capitalcall.claim;

import java.util.ArrayList;
import java.util.List;

public record ManualCapitalCallAgreementLabelLengthRule(int maxLength) implements ManualCapitalCallAgreementRule {
    @Override
    public List<String> check(ManualCapitalCallAgreement item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
