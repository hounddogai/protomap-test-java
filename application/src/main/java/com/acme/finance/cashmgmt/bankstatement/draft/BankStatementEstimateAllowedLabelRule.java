package com.acme.finance.cashmgmt.bankstatement.draft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record BankStatementEstimateAllowedLabelRule(List<String> allowed) implements BankStatementEstimateRule {
    @Override
    public List<String> check(BankStatementEstimate item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is below minimum", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
