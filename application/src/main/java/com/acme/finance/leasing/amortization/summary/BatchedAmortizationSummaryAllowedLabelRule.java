package com.acme.finance.leasing.amortization.summary;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record BatchedAmortizationSummaryAllowedLabelRule(
        List<String> allowed) implements BatchedAmortizationSummaryRule {
    @Override
    public List<String> check(BatchedAmortizationSummary item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is inconsistent", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
