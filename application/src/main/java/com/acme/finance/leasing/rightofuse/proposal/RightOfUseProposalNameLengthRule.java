package com.acme.finance.leasing.rightofuse.proposal;

import java.util.ArrayList;
import java.util.List;

public record RightOfUseProposalNameLengthRule(int maxLength) implements RightOfUseProposalRule {
    @Override
    public List<String> check(RightOfUseProposal item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
