package com.acme.finance.investor.commitment.baseline;

import java.util.ArrayList;
import java.util.List;

public record GlobalCommitmentWindowExternalRefLengthRule(int maxLength) implements GlobalCommitmentWindowRule {
    @Override
    public List<String> check(GlobalCommitmentWindow item) {
        int size = item.getExternalRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("external ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
