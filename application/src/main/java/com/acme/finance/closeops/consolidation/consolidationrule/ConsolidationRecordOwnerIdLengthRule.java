package com.acme.finance.closeops.consolidation.consolidationrule;

import java.util.ArrayList;
import java.util.List;

public record ConsolidationRecordOwnerIdLengthRule(int maxLength) implements ConsolidationRecordRule {
    @Override
    public List<String> check(ConsolidationRecord item) {
        int size = item.getOwnerId().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("owner id is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
