package com.acme.finance.spendctl.spendlimit.limitexception;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record WeightedSpendLimitProposalAllowedSourceRule(
        List<String> allowed) implements WeightedSpendLimitProposalRule {
    @Override
    public List<String> check(WeightedSpendLimitProposal item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getSource()))) {
            return new ArrayList<>(List.of(String.format("source %s is missing", item.getSource())));
        }
        return new ArrayList<>();
    }
}
