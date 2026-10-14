package com.acme.finance.investor.capitalcall.claim;

import java.util.ArrayList;
import java.util.List;

public record ManualCapitalCallAgreementRequiredCodeRule(String message) implements ManualCapitalCallAgreementRule {
    @Override
    public List<String> check(ManualCapitalCallAgreement item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
