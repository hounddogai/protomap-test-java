package com.acme.finance.closeops.elimination.eliminationcycle;

import java.util.ArrayList;
import java.util.List;

public record EliminationAgreementRequiredCodeRule(String message) implements EliminationAgreementRule {
    @Override
    public List<String> check(EliminationAgreement item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
