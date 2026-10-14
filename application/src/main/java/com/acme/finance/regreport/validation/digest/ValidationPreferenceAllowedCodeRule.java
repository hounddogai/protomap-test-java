package com.acme.finance.regreport.validation.digest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ValidationPreferenceAllowedCodeRule(List<String> allowed) implements ValidationPreferenceRule {
    @Override
    public List<String> check(ValidationPreference item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is stale", item.getCode())));
        }
        return new ArrayList<>();
    }
}
