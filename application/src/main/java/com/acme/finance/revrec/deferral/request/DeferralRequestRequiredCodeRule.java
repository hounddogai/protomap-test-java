package com.acme.finance.revrec.deferral.request;

import java.util.ArrayList;
import java.util.List;

public record DeferralRequestRequiredCodeRule(String message) implements DeferralRequestRule {
    @Override
    public List<String> check(DeferralRequest item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
