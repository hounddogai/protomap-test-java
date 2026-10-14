package com.acme.finance.closeops.consolidation.consolidationrule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ConsolidationRecordAllowedTitleRule(List<String> allowed) implements ConsolidationRecordRule {
    @Override
    public List<String> check(ConsolidationRecord item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is below minimum", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
