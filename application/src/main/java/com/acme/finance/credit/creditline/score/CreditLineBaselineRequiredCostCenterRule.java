package com.acme.finance.credit.creditline.score;

import java.util.ArrayList;
import java.util.List;

public record CreditLineBaselineRequiredCostCenterRule(String message) implements CreditLineBaselineRule {
    @Override
    public List<String> check(CreditLineBaseline item) {
        if ("".equals(item.getCostCenter().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
