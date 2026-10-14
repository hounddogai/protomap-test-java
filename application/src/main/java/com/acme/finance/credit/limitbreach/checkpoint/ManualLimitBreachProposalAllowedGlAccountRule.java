package com.acme.finance.credit.limitbreach.checkpoint;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ManualLimitBreachProposalAllowedGlAccountRule(
        List<String> allowed) implements ManualLimitBreachProposalRule {
    @Override
    public List<String> check(ManualLimitBreachProposal item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getGlAccount()))) {
            return new ArrayList<>(List.of(String.format("gl account %s is missing", item.getGlAccount())));
        }
        return new ArrayList<>();
    }
}
