package com.acme.finance.fpna.headcountplan.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanReservationCountryLengthRule(int maxLength) implements HeadcountPlanReservationRule {
    @Override
    public List<String> check(HeadcountPlanReservation item) {
        int size = item.getCountry().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("country is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
