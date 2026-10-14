package com.acme.finance.revrec.deferral.reservation;

import java.util.ArrayList;
import java.util.List;

public record DeferralReservationChecksumLengthRule(int maxLength) implements DeferralReservationRule {
    @Override
    public List<String> check(DeferralReservation item) {
        int size = item.getChecksum().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("checksum is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
