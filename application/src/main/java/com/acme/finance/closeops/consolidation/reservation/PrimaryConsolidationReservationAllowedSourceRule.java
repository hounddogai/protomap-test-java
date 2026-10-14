package com.acme.finance.closeops.consolidation.reservation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PrimaryConsolidationReservationAllowedSourceRule(
        List<String> allowed) implements PrimaryConsolidationReservationRule {
    @Override
    public List<String> check(PrimaryConsolidationReservation item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getSource()))) {
            return new ArrayList<>(List.of(String.format("source %s is blocked", item.getSource())));
        }
        return new ArrayList<>();
    }
}
