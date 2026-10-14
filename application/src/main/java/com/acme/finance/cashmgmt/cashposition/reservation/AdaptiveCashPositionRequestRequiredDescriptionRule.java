package com.acme.finance.cashmgmt.cashposition.reservation;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveCashPositionRequestRequiredDescriptionRule(
        String message) implements AdaptiveCashPositionRequestRule {
    @Override
    public List<String> check(AdaptiveCashPositionRequest item) {
        if ("".equals(item.getDescription().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
