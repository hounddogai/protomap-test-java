package com.acme.finance.credit.covenant.agreement;

import java.util.ArrayList;
import java.util.List;

public record CovenantAgreementRequiredCodeRule(String message) implements CovenantAgreementRule {
    @Override
    public List<String> check(CovenantAgreement item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
