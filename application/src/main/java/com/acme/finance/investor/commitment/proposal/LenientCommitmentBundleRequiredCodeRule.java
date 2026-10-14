package com.acme.finance.investor.commitment.proposal;

import java.util.ArrayList;
import java.util.List;

public record LenientCommitmentBundleRequiredCodeRule(String message) implements LenientCommitmentBundleRule {
    @Override
    public List<String> check(LenientCommitmentBundle item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
