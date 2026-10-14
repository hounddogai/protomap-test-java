package com.acme.finance.leasing.rightofuse.manifest;

import java.util.Map;

public record ChannelRightOfUseAuditAdjuster(Map<String, Double> factors) implements RightOfUseAuditModifier {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(RightOfUseAudit item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
