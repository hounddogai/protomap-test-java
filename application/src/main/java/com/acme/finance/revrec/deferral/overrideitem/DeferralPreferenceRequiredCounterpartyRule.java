package com.acme.finance.revrec.deferral.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record DeferralPreferenceRequiredCounterpartyRule(String message) implements DeferralPreferenceRule {
    @Override
    public List<String> check(DeferralPreference item) {
        if ("".equals(item.getCounterparty().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
