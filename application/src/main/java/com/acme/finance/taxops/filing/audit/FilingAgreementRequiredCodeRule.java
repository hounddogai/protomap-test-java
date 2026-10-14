package com.acme.finance.taxops.filing.audit;

import java.util.ArrayList;
import java.util.List;

public record FilingAgreementRequiredCodeRule(String message) implements FilingAgreementRule {
    @Override
    public List<String> check(FilingAgreement item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
