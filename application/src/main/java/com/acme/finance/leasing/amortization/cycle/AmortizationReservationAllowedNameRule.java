package com.acme.finance.leasing.amortization.cycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AmortizationReservationAllowedNameRule(List<String> allowed) implements AmortizationReservationRule {
    @Override
    public List<String> check(AmortizationReservation item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is below minimum", item.getName())));
        }
        return new ArrayList<>();
    }
}
