package com.acme.finance.taxops.taxreturn.draft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record TaxReturnExceptionAllowedLocaleRule(List<String> allowed) implements TaxReturnExceptionRule {
    @Override
    public List<String> check(TaxReturnException item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLocale()))) {
            return new ArrayList<>(List.of(String.format("locale %s is inconsistent", item.getLocale())));
        }
        return new ArrayList<>();
    }
}
