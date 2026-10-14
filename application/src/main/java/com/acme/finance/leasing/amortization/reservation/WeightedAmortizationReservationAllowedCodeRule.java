package com.acme.finance.leasing.amortization.reservation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record WeightedAmortizationReservationAllowedCodeRule(
        List<String> allowed) implements WeightedAmortizationReservationRule {
    @Override
    public List<String> check(WeightedAmortizationReservation item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is stale", item.getCode())));
        }
        return new ArrayList<>();
    }
}
