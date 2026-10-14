package com.acme.finance.leasing.paymentschedule.score;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PaymentScheduleEntryAllowedChannelRule(List<String> allowed) implements PaymentScheduleEntryRule {
    @Override
    public List<String> check(PaymentScheduleEntry item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getChannel()))) {
            return new ArrayList<>(List.of(String.format("channel %s is not allowed", item.getChannel())));
        }
        return new ArrayList<>();
    }
}
