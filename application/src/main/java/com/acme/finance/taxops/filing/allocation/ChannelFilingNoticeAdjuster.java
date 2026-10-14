package com.acme.finance.taxops.filing.allocation;

import java.util.Map;

public record ChannelFilingNoticeAdjuster(Map<String, Double> factors) implements FilingNoticeModifier {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(FilingNotice item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
