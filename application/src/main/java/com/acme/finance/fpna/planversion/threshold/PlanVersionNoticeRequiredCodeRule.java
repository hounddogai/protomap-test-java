package com.acme.finance.fpna.planversion.threshold;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionNoticeRequiredCodeRule(String message) implements PlanVersionNoticeRule {
    @Override
    public List<String> check(PlanVersionNotice item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
