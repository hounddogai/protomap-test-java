package com.acme.finance.investor.commitment.proposal;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LenientCommitmentBundleAllowedCodeRule(List<String> allowed) implements LenientCommitmentBundleRule {
    @Override
    public List<String> check(LenientCommitmentBundle item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is below minimum", item.getCode())));
        }
        return new ArrayList<>();
    }
}
