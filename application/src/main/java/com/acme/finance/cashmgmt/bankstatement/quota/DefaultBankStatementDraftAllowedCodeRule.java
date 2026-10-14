package com.acme.finance.cashmgmt.bankstatement.quota;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record DefaultBankStatementDraftAllowedCodeRule(List<String> allowed) implements DefaultBankStatementDraftRule {
    @Override
    public List<String> check(DefaultBankStatementDraft item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is out of range", item.getCode())));
        }
        return new ArrayList<>();
    }
}
