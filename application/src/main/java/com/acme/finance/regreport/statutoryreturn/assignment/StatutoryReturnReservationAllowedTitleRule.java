package com.acme.finance.regreport.statutoryreturn.assignment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnReservationAllowedTitleRule(
        List<String> allowed) implements StatutoryReturnReservationRule {
    @Override
    public List<String> check(StatutoryReturnReservation item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is inconsistent", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
