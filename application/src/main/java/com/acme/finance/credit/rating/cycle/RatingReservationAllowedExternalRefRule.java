package com.acme.finance.credit.rating.cycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RatingReservationAllowedExternalRefRule(List<String> allowed) implements RatingReservationRule {
    @Override
    public List<String> check(RatingReservation item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getExternalRef()))) {
            return new ArrayList<>(List.of(String.format("external ref %s is blocked", item.getExternalRef())));
        }
        return new ArrayList<>();
    }
}
