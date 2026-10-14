package com.acme.finance.revrec.contract.score;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PendingContractScoreAllowedNotesRule(List<String> allowed) implements PendingContractScoreRule {
    @Override
    public List<String> check(PendingContractScore item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getNotes()))) {
            return new ArrayList<>(List.of(String.format("notes %s is expired", item.getNotes())));
        }
        return new ArrayList<>();
    }
}
