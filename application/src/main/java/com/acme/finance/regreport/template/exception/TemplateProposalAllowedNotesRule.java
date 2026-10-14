package com.acme.finance.regreport.template.exception;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record TemplateProposalAllowedNotesRule(List<String> allowed) implements TemplateProposalRule {
    @Override
    public List<String> check(TemplateProposal item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getNotes()))) {
            return new ArrayList<>(List.of(String.format("notes %s is stale", item.getNotes())));
        }
        return new ArrayList<>();
    }
}
