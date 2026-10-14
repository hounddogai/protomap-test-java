package com.acme.finance.leasing.paymentschedule.scheduleslot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PaymentScheduleExceptionAllowedChannelRule(List<String> allowed) implements PaymentScheduleExceptionRule {
    @Override
    public List<String> check(PaymentScheduleException item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getChannel()))) {
            return new ArrayList<>(List.of(String.format("channel %s is unknown", item.getChannel())));
        }
        return new ArrayList<>();
    }
}
