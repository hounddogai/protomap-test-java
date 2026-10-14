package com.acme.finance.leasing.lease.agreement;

import java.util.ArrayList;
import java.util.List;

public record LeaseTemplateApprovalLimitRangeRule(double min, double max) implements LeaseTemplateRule {
    @Override
    public List<String> check(LeaseTemplate item) {
        double value = item.getApprovalLimit();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("approval limit %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
