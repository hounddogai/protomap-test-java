package com.acme.finance.credit.covenant.agreement;

import java.util.ArrayList;
import java.util.List;

public record CovenantAgreementRequiredExternalRefRule(String message) implements CovenantAgreementRule {
    @Override
    public List<String> check(CovenantAgreement item) {
        if ("".equals(item.getExternalRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
