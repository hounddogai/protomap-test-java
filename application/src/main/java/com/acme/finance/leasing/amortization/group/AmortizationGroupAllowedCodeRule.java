package com.acme.finance.leasing.amortization.group;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AmortizationGroupAllowedCodeRule(List<String> allowed) implements AmortizationGroupRule {
    @Override
    public List<String> check(AmortizationGroup item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is too long", item.getCode())));
        }
        return new ArrayList<>();
    }
}
