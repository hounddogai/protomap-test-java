package com.acme.finance.regreport.statutoryreturn.score;

import java.util.ArrayList;
import java.util.List;

public record LegacyStatutoryReturnScoreRequiredCostCenterRule(
        String message) implements LegacyStatutoryReturnScoreRule {
    @Override
    public List<String> check(LegacyStatutoryReturnScore item) {
        if ("".equals(item.getCostCenter().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
