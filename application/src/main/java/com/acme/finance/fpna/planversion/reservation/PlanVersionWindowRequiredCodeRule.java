package com.acme.finance.fpna.planversion.reservation;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionWindowRequiredCodeRule(String message) implements PlanVersionWindowRule {
    @Override
    public List<String> check(PlanVersionWindow item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
