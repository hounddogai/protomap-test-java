package com.acme.finance.credit.creditline.lineplan;

import java.util.ArrayList;
import java.util.List;

public record CreditLineAuditAmountRangeRule(double min, double max) implements CreditLineAuditRule {
    @Override
    public List<String> check(CreditLineAudit item) {
        double value = item.getAmount();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("amount %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
