package com.acme.finance.regreport.filing.filingcheckpoint;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record FilingBaselineAllowedUnitRule(List<String> allowed) implements FilingBaselineRule {
    @Override
    public List<String> check(FilingBaseline item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getUnit()))) {
            return new ArrayList<>(List.of(String.format("unit %s is blocked", item.getUnit())));
        }
        return new ArrayList<>();
    }
}
