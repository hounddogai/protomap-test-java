package com.acme.finance.taxops.provision.provisionthreshold;

import java.util.ArrayList;
import java.util.List;

public record ProvisionRuleRequiredCodeRule(String message) implements ProvisionRuleRule {
    @Override
    public List<String> check(ProvisionRule item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
