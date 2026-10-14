package com.acme.finance.taxops.taxreturn.batch;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ScheduledTaxReturnProposalAllowedTitleRule(
        List<String> allowed) implements ScheduledTaxReturnProposalRule {
    @Override
    public List<String> check(ScheduledTaxReturnProposal item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is expired", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
