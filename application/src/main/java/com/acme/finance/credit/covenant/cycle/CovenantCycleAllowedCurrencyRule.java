package com.acme.finance.credit.covenant.cycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CovenantCycleAllowedCurrencyRule(List<String> allowed) implements CovenantCycleRule {
    @Override
    public List<String> check(CovenantCycle item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCurrency()))) {
            return new ArrayList<>(List.of(String.format("currency %s is too long", item.getCurrency())));
        }
        return new ArrayList<>();
    }
}
