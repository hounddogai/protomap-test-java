package com.acme.finance.taxops.taxlot.plan;

import java.util.ArrayList;
import java.util.List;

public record TaxLotNoticeApprovalLimitRangeRule(double min, double max) implements TaxLotNoticeRule {
    @Override
    public List<String> check(TaxLotNotice item) {
        double value = item.getApprovalLimit();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("approval limit %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
