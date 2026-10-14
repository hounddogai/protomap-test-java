package com.acme.finance.leasing.amortization.notice;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LenientAmortizationLedgerAllowedSummaryRule(
        List<String> allowed) implements LenientAmortizationLedgerRule {
    @Override
    public List<String> check(LenientAmortizationLedger item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getSummary()))) {
            return new ArrayList<>(List.of(String.format("summary %s is stale", item.getSummary())));
        }
        return new ArrayList<>();
    }
}
