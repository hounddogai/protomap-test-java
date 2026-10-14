package com.acme.finance.leasing.amortization.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AmortizationClaimAllowedCodeRule(List<String> allowed) implements AmortizationClaimRule {
    @Override
    public List<String> check(AmortizationClaim item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is out of range", item.getCode())));
        }
        return new ArrayList<>();
    }
}
