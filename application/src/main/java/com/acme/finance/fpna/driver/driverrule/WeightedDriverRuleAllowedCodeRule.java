package com.acme.finance.fpna.driver.driverrule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record WeightedDriverRuleAllowedCodeRule(List<String> allowed) implements WeightedDriverRuleRule {
    @Override
    public List<String> check(WeightedDriverRule item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is blocked", item.getCode())));
        }
        return new ArrayList<>();
    }
}
