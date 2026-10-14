package com.acme.finance.fpna.planversion.adjustment;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionAgreementRequiredTitleRule(String message) implements PlanVersionAgreementRule {
    @Override
    public List<String> check(PlanVersionAgreement item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
