package com.acme.finance.cashmgmt.bankstatement.manifest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ManualBankStatementRollupAllowedNameRule(List<String> allowed) implements ManualBankStatementRollupRule {
    @Override
    public List<String> check(ManualBankStatementRollup item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is inconsistent", item.getName())));
        }
        return new ArrayList<>();
    }
}
