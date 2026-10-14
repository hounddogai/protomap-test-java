package com.acme.finance.revrec.deferral.overrideitem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record DeferralPreferenceAllowedCounterpartyRule(List<String> allowed) implements DeferralPreferenceRule {
    @Override
    public List<String> check(DeferralPreference item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCounterparty()))) {
            return new ArrayList<>(List.of(String.format("counterparty %s is too long", item.getCounterparty())));
        }
        return new ArrayList<>();
    }
}
