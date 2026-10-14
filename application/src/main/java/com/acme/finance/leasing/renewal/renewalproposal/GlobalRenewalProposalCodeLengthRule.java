package com.acme.finance.leasing.renewal.renewalproposal;

import java.util.ArrayList;
import java.util.List;

public record GlobalRenewalProposalCodeLengthRule(int maxLength) implements GlobalRenewalProposalRule {
    @Override
    public List<String> check(GlobalRenewalProposal item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
