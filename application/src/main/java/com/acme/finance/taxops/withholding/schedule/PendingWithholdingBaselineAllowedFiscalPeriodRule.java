package com.acme.finance.taxops.withholding.schedule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PendingWithholdingBaselineAllowedFiscalPeriodRule(
        List<String> allowed) implements PendingWithholdingBaselineRule {
    @Override
    public List<String> check(PendingWithholdingBaseline item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getFiscalPeriod()))) {
            return new ArrayList<>(List.of(String.format("fiscal period %s is blocked", item.getFiscalPeriod())));
        }
        return new ArrayList<>();
    }
}
