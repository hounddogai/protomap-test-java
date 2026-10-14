package com.acme.finance.regreport.template.policy;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record FallbackTemplateAllocationAllowedCodeRule(
        List<String> allowed) implements FallbackTemplateAllocationRule {
    @Override
    public List<String> check(FallbackTemplateAllocation item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is stale", item.getCode())));
        }
        return new ArrayList<>();
    }
}
