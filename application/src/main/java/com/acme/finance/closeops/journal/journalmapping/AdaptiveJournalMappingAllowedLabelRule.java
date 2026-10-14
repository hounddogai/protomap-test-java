package com.acme.finance.closeops.journal.journalmapping;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AdaptiveJournalMappingAllowedLabelRule(List<String> allowed) implements AdaptiveJournalMappingRule {
    @Override
    public List<String> check(AdaptiveJournalMapping item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is inconsistent", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
