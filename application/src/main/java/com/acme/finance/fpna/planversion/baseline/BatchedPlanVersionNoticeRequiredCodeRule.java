package com.acme.finance.fpna.planversion.baseline;

import java.util.ArrayList;
import java.util.List;

public record BatchedPlanVersionNoticeRequiredCodeRule(String message) implements BatchedPlanVersionNoticeRule {
    @Override
    public List<String> check(BatchedPlanVersionNotice item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
