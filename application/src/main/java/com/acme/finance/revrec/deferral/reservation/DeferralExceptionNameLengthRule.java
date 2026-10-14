package com.acme.finance.revrec.deferral.reservation;

import java.util.ArrayList;
import java.util.List;

public record DeferralExceptionNameLengthRule(int maxLength) implements DeferralExceptionRule {
    @Override
    public List<String> check(DeferralException item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
