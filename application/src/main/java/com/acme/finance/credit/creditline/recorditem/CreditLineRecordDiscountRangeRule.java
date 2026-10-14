package com.acme.finance.credit.creditline.recorditem;

import java.util.ArrayList;
import java.util.List;

public record CreditLineRecordDiscountRangeRule(double min, double max) implements CreditLineRecordRule {
    @Override
    public List<String> check(CreditLineRecord item) {
        double value = item.getDiscount();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("discount %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("discount %s is above %s", value, max));
        }
        return problems;
    }
}
