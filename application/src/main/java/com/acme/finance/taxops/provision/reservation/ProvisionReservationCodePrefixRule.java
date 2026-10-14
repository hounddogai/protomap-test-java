package com.acme.finance.taxops.provision.reservation;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ProvisionReservationCodePrefixRule(String prefix) implements ProvisionReservationRule {
    @Override
    public List<String> check(ProvisionReservation item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
