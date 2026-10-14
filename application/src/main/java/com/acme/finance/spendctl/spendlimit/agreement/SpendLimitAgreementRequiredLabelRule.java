package com.acme.finance.spendctl.spendlimit.agreement;

import java.util.ArrayList;
import java.util.List;

public record SpendLimitAgreementRequiredLabelRule(String message) implements SpendLimitAgreementRule {
    @Override
    public List<String> check(SpendLimitAgreement item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
