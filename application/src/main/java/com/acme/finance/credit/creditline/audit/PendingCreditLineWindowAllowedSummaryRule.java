package com.acme.finance.credit.creditline.audit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PendingCreditLineWindowAllowedSummaryRule(List<String> allowed) implements PendingCreditLineWindowRule {
    @Override
    public List<String> check(PendingCreditLineWindow item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getSummary()))) {
            return new ArrayList<>(List.of(String.format("summary %s is inconsistent", item.getSummary())));
        }
        return new ArrayList<>();
    }
}
