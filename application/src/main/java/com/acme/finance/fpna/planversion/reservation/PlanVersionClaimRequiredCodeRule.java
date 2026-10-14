package com.acme.finance.fpna.planversion.reservation;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionClaimRequiredCodeRule(String message) implements PlanVersionClaimRule {
    @Override
    public List<String> check(PlanVersionClaim item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
