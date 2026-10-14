package com.acme.finance.credit.creditline.lineplan;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CappedCreditLineOverrideAllowedUnitRule(List<String> allowed) implements CappedCreditLineOverrideRule {
    @Override
    public List<String> check(CappedCreditLineOverride item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getUnit()))) {
            return new ArrayList<>(List.of(String.format("unit %s is missing", item.getUnit())));
        }
        return new ArrayList<>();
    }
}
