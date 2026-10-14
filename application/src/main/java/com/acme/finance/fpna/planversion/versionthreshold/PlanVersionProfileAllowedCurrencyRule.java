package com.acme.finance.fpna.planversion.versionthreshold;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PlanVersionProfileAllowedCurrencyRule(List<String> allowed) implements PlanVersionProfileRule {
    @Override
    public List<String> check(PlanVersionProfile item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCurrency()))) {
            return new ArrayList<>(List.of(String.format("currency %s is out of range", item.getCurrency())));
        }
        return new ArrayList<>();
    }
}
