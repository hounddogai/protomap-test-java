package com.acme.finance.closeops.consolidation.consolidationrule;

import java.util.ArrayList;
import java.util.List;

public record ConsolidationDraftGlAccountLengthRule(int maxLength) implements ConsolidationDraftRule {
    @Override
    public List<String> check(ConsolidationDraft item) {
        int size = item.getGlAccount().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("gl account is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
