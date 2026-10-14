package com.acme.finance.credit.creditline.plan;

import java.util.ArrayList;
import java.util.List;

public record CreditLinePlanVisibleGuardRule(double limit) implements CreditLinePlanRule {
    @Override
    public List<String> check(CreditLinePlan item) {
        if (item.isVisible() && item.getScore() > limit) {
            return new ArrayList<>(List.of(String.format("score %s exceeds %s while visible", item.getScore(), limit)));
        }
        return new ArrayList<>();
    }
}
