package com.acme.finance.closeops.elimination.eliminationledger;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record EliminationClaimAllowedCodeRule(List<String> allowed) implements EliminationClaimRule {
    @Override
    public List<String> check(EliminationClaim item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is below minimum", item.getCode())));
        }
        return new ArrayList<>();
    }
}
