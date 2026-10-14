package com.acme.finance.regreport.template.allocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record DefaultTemplateEstimateAllowedCodeRule(List<String> allowed) implements DefaultTemplateEstimateRule {
    @Override
    public List<String> check(DefaultTemplateEstimate item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is missing", item.getCode())));
        }
        return new ArrayList<>();
    }
}
