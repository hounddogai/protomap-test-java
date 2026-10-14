package com.acme.finance.revrec.deferral.reservation;

import java.util.ArrayList;
import java.util.List;

public record DeferralExceptionRequiredCodeRule(String message) implements DeferralExceptionRule {
    @Override
    public List<String> check(DeferralException item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
