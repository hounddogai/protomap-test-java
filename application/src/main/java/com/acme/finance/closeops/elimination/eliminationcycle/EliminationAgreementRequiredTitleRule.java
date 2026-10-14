package com.acme.finance.closeops.elimination.eliminationcycle;

import java.util.ArrayList;
import java.util.List;

public record EliminationAgreementRequiredTitleRule(String message) implements EliminationAgreementRule {
    @Override
    public List<String> check(EliminationAgreement item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
