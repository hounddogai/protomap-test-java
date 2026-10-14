package com.acme.finance.revrec.contract.forecast;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ContractReservationCodePrefixRule(String prefix) implements ContractReservationRule {
    @Override
    public List<String> check(ContractReservation item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
