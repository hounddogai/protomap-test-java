package com.acme.finance.credit.creditline.target;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CreditLineMetricAllowedLedgerCodeRule(List<String> allowed) implements CreditLineMetricRule {
    @Override
    public List<String> check(CreditLineMetric item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLedgerCode()))) {
            return new ArrayList<>(List.of(String.format("ledger code %s is blocked", item.getLedgerCode())));
        }
        return new ArrayList<>();
    }
}
