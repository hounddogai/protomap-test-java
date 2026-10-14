package com.acme.finance.regreport.validation.mapping;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ValidationOverrideAllowedCodeRule(List<String> allowed) implements ValidationOverrideRule {
    @Override
    public List<String> check(ValidationOverride item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is too long", item.getCode())));
        }
        return new ArrayList<>();
    }
}
