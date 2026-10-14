package com.acme.finance.revrec.deferral.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record FallbackDeferralOverrideRequiredOwnerIdRule(String message) implements FallbackDeferralOverrideRule {
    @Override
    public List<String> check(FallbackDeferralOverride item) {
        if ("".equals(item.getOwnerId().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
