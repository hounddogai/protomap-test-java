package com.acme.finance.revrec.deferral.reservation;

import java.util.ArrayList;
import java.util.List;

public record GlobalDeferralGroupRequiredCodeRule(String message) implements GlobalDeferralGroupRule {
    @Override
    public List<String> check(GlobalDeferralGroup item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
