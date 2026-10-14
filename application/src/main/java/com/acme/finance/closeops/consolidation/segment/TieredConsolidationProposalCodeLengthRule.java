package com.acme.finance.closeops.consolidation.segment;

import java.util.ArrayList;
import java.util.List;

public record TieredConsolidationProposalCodeLengthRule(int maxLength) implements TieredConsolidationProposalRule {
    @Override
    public List<String> check(TieredConsolidationProposal item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
