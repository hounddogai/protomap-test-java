package com.acme.finance.taxops.taxlot.plan;

import java.util.Map;

public record ChannelTaxLotNoticeAdjuster(Map<String, Double> factors) implements TaxLotNoticeFactor {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(TaxLotNotice item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
