package com.acme.finance.closeops.journal.reservation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record JournalReservationAllowedUnitRule(List<String> allowed) implements JournalReservationRule {
    @Override
    public List<String> check(JournalReservation item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getUnit()))) {
            return new ArrayList<>(List.of(String.format("unit %s is blocked", item.getUnit())));
        }
        return new ArrayList<>();
    }
}
