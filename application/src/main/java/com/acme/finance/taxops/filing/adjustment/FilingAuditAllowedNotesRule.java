package com.acme.finance.taxops.filing.adjustment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record FilingAuditAllowedNotesRule(List<String> allowed) implements FilingAuditRule {
    @Override
    public List<String> check(FilingAudit item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getNotes()))) {
            return new ArrayList<>(List.of(String.format("notes %s is stale", item.getNotes())));
        }
        return new ArrayList<>();
    }
}
