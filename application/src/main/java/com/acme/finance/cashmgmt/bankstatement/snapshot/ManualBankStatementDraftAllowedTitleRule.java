package com.acme.finance.cashmgmt.bankstatement.snapshot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ManualBankStatementDraftAllowedTitleRule(List<String> allowed) implements ManualBankStatementDraftRule {
    @Override
    public List<String> check(ManualBankStatementDraft item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is too long", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
