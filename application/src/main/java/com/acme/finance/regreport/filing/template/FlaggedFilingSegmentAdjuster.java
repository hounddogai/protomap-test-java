package com.acme.finance.regreport.filing.template;

import com.acme.finance.kit.flags.Registry;

public record FlaggedFilingSegmentAdjuster(
        Registry flags,
        String flag,
        double percent) implements FilingSegmentModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(FilingSegment item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
