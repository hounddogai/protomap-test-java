package com.acme.finance.investor.capitalcall.claim;

import java.util.ArrayList;
import java.util.List;

public record ManualCapitalCallAgreementRequiredLabelRule(String message) implements ManualCapitalCallAgreementRule {
    @Override
    public List<String> check(ManualCapitalCallAgreement item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
