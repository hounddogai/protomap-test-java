package com.acme.finance.credit.covenant.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record GlobalCovenantReservationAllowedCodeRule(List<String> allowed) implements GlobalCovenantReservationRule {
    @Override
    public List<String> check(GlobalCovenantReservation item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is out of range", item.getCode())));
        }
        return new ArrayList<>();
    }
}
