package com.acme.finance.revrec.contract.score;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LenientContractReservationAllowedNameRule(
        List<String> allowed) implements LenientContractReservationRule {
    @Override
    public List<String> check(LenientContractReservation item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is stale", item.getName())));
        }
        return new ArrayList<>();
    }
}
