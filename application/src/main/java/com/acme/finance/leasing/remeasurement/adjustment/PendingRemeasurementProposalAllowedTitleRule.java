package com.acme.finance.leasing.remeasurement.adjustment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PendingRemeasurementProposalAllowedTitleRule(
        List<String> allowed) implements PendingRemeasurementProposalRule {
    @Override
    public List<String> check(PendingRemeasurementProposal item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is duplicated", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
