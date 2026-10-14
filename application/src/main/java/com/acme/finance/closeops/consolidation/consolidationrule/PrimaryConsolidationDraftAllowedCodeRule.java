package com.acme.finance.closeops.consolidation.consolidationrule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PrimaryConsolidationDraftAllowedCodeRule(List<String> allowed) implements PrimaryConsolidationDraftRule {
    @Override
    public List<String> check(PrimaryConsolidationDraft item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is stale", item.getCode())));
        }
        return new ArrayList<>();
    }
}
