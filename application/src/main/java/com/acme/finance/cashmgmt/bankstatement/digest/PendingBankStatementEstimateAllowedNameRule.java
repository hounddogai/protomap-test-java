package com.acme.finance.cashmgmt.bankstatement.digest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PendingBankStatementEstimateAllowedNameRule(
        List<String> allowed) implements PendingBankStatementEstimateRule {
    @Override
    public List<String> check(PendingBankStatementEstimate item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is below minimum", item.getName())));
        }
        return new ArrayList<>();
    }
}
