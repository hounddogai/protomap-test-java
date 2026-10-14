package com.acme.finance.leasing.renewal.schedule;

import java.util.ArrayList;
import java.util.List;

public record WeightedRenewalAgreementRequiredCodeRule(String message) implements WeightedRenewalAgreementRule {
    @Override
    public List<String> check(WeightedRenewalAgreement item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
