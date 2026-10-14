package com.acme.finance.spendctl.spendlimit.agreement;

import java.util.ArrayList;
import java.util.List;

public record SpendLimitAgreementLabelLengthRule(int maxLength) implements SpendLimitAgreementRule {
    @Override
    public List<String> check(SpendLimitAgreement item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
