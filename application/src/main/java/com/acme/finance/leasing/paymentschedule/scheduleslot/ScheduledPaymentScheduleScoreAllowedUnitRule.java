package com.acme.finance.leasing.paymentschedule.scheduleslot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ScheduledPaymentScheduleScoreAllowedUnitRule(
        List<String> allowed) implements ScheduledPaymentScheduleScoreRule {
    @Override
    public List<String> check(ScheduledPaymentScheduleScore item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getUnit()))) {
            return new ArrayList<>(List.of(String.format("unit %s is too long", item.getUnit())));
        }
        return new ArrayList<>();
    }
}
