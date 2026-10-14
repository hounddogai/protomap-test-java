package com.acme.finance.cashmgmt.cashposition.target;

import java.util.ArrayList;
import java.util.List;

public record LenientCashPositionTargetRequiredLabelRule(String message) implements LenientCashPositionTargetRule {
    @Override
    public List<String> check(LenientCashPositionTarget item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
