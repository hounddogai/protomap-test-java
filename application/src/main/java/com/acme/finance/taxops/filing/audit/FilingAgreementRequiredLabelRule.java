package com.acme.finance.taxops.filing.audit;

import java.util.ArrayList;
import java.util.List;

public record FilingAgreementRequiredLabelRule(String message) implements FilingAgreementRule {
    @Override
    public List<String> check(FilingAgreement item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
