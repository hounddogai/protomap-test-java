package com.acme.finance.investor.capitalcall.window;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CapitalCallThresholdAllowedCounterpartyRule(List<String> allowed) implements CapitalCallThresholdRule {
    @Override
    public List<String> check(CapitalCallThreshold item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCounterparty()))) {
            return new ArrayList<>(List.of(String.format("counterparty %s is blocked", item.getCounterparty())));
        }
        return new ArrayList<>();
    }
}
