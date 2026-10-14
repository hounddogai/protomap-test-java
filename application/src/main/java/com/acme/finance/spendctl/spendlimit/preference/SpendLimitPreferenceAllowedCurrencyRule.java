package com.acme.finance.spendctl.spendlimit.preference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record SpendLimitPreferenceAllowedCurrencyRule(List<String> allowed) implements SpendLimitPreferenceRule {
    @Override
    public List<String> check(SpendLimitPreference item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCurrency()))) {
            return new ArrayList<>(List.of(String.format("currency %s is too long", item.getCurrency())));
        }
        return new ArrayList<>();
    }
}
