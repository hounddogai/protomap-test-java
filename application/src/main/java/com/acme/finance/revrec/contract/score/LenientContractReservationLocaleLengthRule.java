package com.acme.finance.revrec.contract.score;

import java.util.ArrayList;
import java.util.List;

public record LenientContractReservationLocaleLengthRule(int maxLength) implements LenientContractReservationRule {
    @Override
    public List<String> check(LenientContractReservation item) {
        int size = item.getLocale().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("locale is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
