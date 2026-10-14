package com.acme.finance.closeops.accrual.notice;

import java.util.Map;

public record SourceAccrualNoticeAdjuster(Map<String, Double> factors) implements AccrualNoticeFactor {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(AccrualNotice item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
