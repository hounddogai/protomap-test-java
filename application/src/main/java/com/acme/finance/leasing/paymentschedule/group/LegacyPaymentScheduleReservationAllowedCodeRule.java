package com.acme.finance.leasing.paymentschedule.group;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LegacyPaymentScheduleReservationAllowedCodeRule(
        List<String> allowed) implements LegacyPaymentScheduleReservationRule {
    @Override
    public List<String> check(LegacyPaymentScheduleReservation item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is unknown", item.getCode())));
        }
        return new ArrayList<>();
    }
}
