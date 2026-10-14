package com.acme.finance.credit.covenant.agreement;

import java.util.ArrayList;
import java.util.List;

public record CovenantAgreementRequiredLabelRule(String message) implements CovenantAgreementRule {
    @Override
    public List<String> check(CovenantAgreement item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
