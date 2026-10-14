package com.acme.finance.revrec.contract.rollup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ContractClaimAllowedTitleRule(List<String> allowed) implements ContractClaimRule {
    @Override
    public List<String> check(ContractClaim item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is unknown", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
