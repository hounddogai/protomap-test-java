package com.acme.finance.fpna.planversion.request;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionRequestRequiredPhoneRule(String message) implements PlanVersionRequestRule {
    @Override
    public List<String> check(PlanVersionRequest item) {
        if ("".equals(item.getPhone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
