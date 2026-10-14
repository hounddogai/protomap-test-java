package com.acme.finance.leasing.rightofuse.digest;

import java.util.Map;

public record LabelRightOfUseDigestAdjuster(Map<String, Double> factors) implements RightOfUseDigestModifier {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(RightOfUseDigest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
