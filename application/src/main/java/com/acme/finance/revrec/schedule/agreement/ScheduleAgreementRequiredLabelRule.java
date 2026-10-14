package com.acme.finance.revrec.schedule.agreement;

import java.util.ArrayList;
import java.util.List;

public record ScheduleAgreementRequiredLabelRule(String message) implements ScheduleAgreementRule {
    @Override
    public List<String> check(ScheduleAgreement item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
