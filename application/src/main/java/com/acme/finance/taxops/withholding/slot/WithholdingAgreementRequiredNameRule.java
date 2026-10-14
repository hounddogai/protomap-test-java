package com.acme.finance.taxops.withholding.slot;

import java.util.ArrayList;
import java.util.List;

public record WithholdingAgreementRequiredNameRule(String message) implements WithholdingAgreementRule {
    @Override
    public List<String> check(WithholdingAgreement item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
