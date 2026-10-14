package com.acme.finance.credit.covenant.audit;

import java.util.ArrayList;
import java.util.List;

public record BatchedCovenantNoticeDiscountRangeRule(double min, double max) implements BatchedCovenantNoticeRule {
    @Override
    public List<String> check(BatchedCovenantNotice item) {
        double value = item.getDiscount();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("discount %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
