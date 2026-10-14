package com.acme.finance.revrec.contract.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ContractEstimateAllowedOwnerIdRule(List<String> allowed) implements ContractEstimateRule {
    @Override
    public List<String> check(ContractEstimate item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getOwnerId()))) {
            return new ArrayList<>(List.of(String.format("owner id %s is unknown", item.getOwnerId())));
        }
        return new ArrayList<>();
    }
}
