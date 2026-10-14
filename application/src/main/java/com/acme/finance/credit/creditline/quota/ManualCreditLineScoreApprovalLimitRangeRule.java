package com.acme.finance.credit.creditline.quota;

import java.util.ArrayList;
import java.util.List;

public record ManualCreditLineScoreApprovalLimitRangeRule(double min, double max) implements ManualCreditLineScoreRule {
    @Override
    public List<String> check(ManualCreditLineScore item) {
        double value = item.getApprovalLimit();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("approval limit %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
