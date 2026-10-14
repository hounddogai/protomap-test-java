package com.acme.finance.leasing.paymentschedule.checkpoint;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record WeightedPaymentScheduleOverrideAllowedContactEmailRule(
        List<String> allowed) implements WeightedPaymentScheduleOverrideRule {
    @Override
    public List<String> check(WeightedPaymentScheduleOverride item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getContactEmail()))) {
            return new ArrayList<>(List.of(String.format("contact email %s is not allowed", item.getContactEmail())));
        }
        return new ArrayList<>();
    }
}
