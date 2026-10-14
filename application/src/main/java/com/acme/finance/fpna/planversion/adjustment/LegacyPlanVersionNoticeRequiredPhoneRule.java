package com.acme.finance.fpna.planversion.adjustment;

import java.util.ArrayList;
import java.util.List;

public record LegacyPlanVersionNoticeRequiredPhoneRule(String message) implements LegacyPlanVersionNoticeRule {
    @Override
    public List<String> check(LegacyPlanVersionNotice item) {
        if ("".equals(item.getPhone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
