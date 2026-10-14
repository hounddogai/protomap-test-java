package com.acme.finance.revrec.standaloneprice.adjustment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ManualStandalonePriceRuleAllowedLocaleRule(
        List<String> allowed) implements ManualStandalonePriceRuleRule {
    @Override
    public List<String> check(ManualStandalonePriceRule item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLocale()))) {
            return new ArrayList<>(List.of(String.format("locale %s is blocked", item.getLocale())));
        }
        return new ArrayList<>();
    }
}
