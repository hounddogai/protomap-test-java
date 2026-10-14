package com.acme.finance.revrec.deferral.request;

import java.util.ArrayList;
import java.util.List;

public record DeferralBundleRequiredCodeRule(String message) implements DeferralBundleRule {
    @Override
    public List<String> check(DeferralBundle item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
