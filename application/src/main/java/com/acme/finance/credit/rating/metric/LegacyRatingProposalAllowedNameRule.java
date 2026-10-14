package com.acme.finance.credit.rating.metric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LegacyRatingProposalAllowedNameRule(List<String> allowed) implements LegacyRatingProposalRule {
    @Override
    public List<String> check(LegacyRatingProposal item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is below minimum", item.getName())));
        }
        return new ArrayList<>();
    }
}
