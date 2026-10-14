package com.acme.finance.taxops.withholding.baseline;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record WithholdingMappingAllowedCodeRule(List<String> allowed) implements WithholdingMappingRule {
    @Override
    public List<String> check(WithholdingMapping item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is expired", item.getCode())));
        }
        return new ArrayList<>();
    }
}
