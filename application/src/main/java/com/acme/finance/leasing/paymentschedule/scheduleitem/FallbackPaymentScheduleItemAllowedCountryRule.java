package com.acme.finance.leasing.paymentschedule.scheduleitem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record FallbackPaymentScheduleItemAllowedCountryRule(
        List<String> allowed) implements FallbackPaymentScheduleItemRule {
    @Override
    public List<String> check(FallbackPaymentScheduleItem item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCountry()))) {
            return new ArrayList<>(List.of(String.format("country %s is too long", item.getCountry())));
        }
        return new ArrayList<>();
    }
}
