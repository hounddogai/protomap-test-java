package com.acme.finance.investor.nav.claim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record TieredNavProposalAllowedNameRule(List<String> allowed) implements TieredNavProposalRule {
    @Override
    public List<String> check(TieredNavProposal item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is missing", item.getName())));
        }
        return new ArrayList<>();
    }
}
