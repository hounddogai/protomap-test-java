package com.acme.finance.taxops.filing.recorditem;

import java.util.ArrayList;
import java.util.List;

public record TieredFilingAgreementRequiredCodeRule(String message) implements TieredFilingAgreementRule {
    @Override
    public List<String> check(TieredFilingAgreement item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
