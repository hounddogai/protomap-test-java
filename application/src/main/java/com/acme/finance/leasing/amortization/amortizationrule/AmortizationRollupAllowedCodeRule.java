package com.acme.finance.leasing.amortization.amortizationrule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AmortizationRollupAllowedCodeRule(List<String> allowed) implements AmortizationRollupRule {
    @Override
    public List<String> check(AmortizationRollup item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is blocked", item.getCode())));
        }
        return new ArrayList<>();
    }
}
