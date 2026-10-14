package com.acme.finance.credit.limitbreach.agreement;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LimitBreachCheckpointAllowedFiscalPeriodRule(List<String> allowed) implements LimitBreachCheckpointRule {
    @Override
    public List<String> check(LimitBreachCheckpoint item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getFiscalPeriod()))) {
            return new ArrayList<>(List.of(String.format("fiscal period %s is duplicated", item.getFiscalPeriod())));
        }
        return new ArrayList<>();
    }
}
