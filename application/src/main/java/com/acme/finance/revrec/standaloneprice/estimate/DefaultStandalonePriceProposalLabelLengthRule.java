package com.acme.finance.revrec.standaloneprice.estimate;

import java.util.ArrayList;
import java.util.List;

public record DefaultStandalonePriceProposalLabelLengthRule(
        int maxLength) implements DefaultStandalonePriceProposalRule {
    @Override
    public List<String> check(DefaultStandalonePriceProposal item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
