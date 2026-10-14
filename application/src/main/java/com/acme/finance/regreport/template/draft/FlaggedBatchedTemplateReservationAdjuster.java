package com.acme.finance.regreport.template.draft;

import com.acme.finance.kit.flags.Registry;

public record FlaggedBatchedTemplateReservationAdjuster(
        Registry flags,
        String flag,
        double percent) implements BatchedTemplateReservationAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(BatchedTemplateReservation item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
