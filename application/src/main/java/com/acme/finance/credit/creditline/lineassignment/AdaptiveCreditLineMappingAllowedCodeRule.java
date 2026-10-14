package com.acme.finance.credit.creditline.lineassignment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AdaptiveCreditLineMappingAllowedCodeRule(List<String> allowed) implements AdaptiveCreditLineMappingRule {
    @Override
    public List<String> check(AdaptiveCreditLineMapping item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is blocked", item.getCode())));
        }
        return new ArrayList<>();
    }
}
