package com.acme.finance.cashmgmt.cashposition.reservation;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveCashPositionRequestRequiredCodeRule(String message) implements AdaptiveCashPositionRequestRule {
    @Override
    public List<String> check(AdaptiveCashPositionRequest item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
