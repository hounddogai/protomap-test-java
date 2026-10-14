package com.acme.finance.investor.commitment.baseline;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CommitmentAuditAllowedNotesRule(List<String> allowed) implements CommitmentAuditRule {
    @Override
    public List<String> check(CommitmentAudit item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getNotes()))) {
            return new ArrayList<>(List.of(String.format("notes %s is too long", item.getNotes())));
        }
        return new ArrayList<>();
    }
}
