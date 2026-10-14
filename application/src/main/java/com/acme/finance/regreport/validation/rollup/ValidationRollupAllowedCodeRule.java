package com.acme.finance.regreport.validation.rollup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ValidationRollupAllowedCodeRule(List<String> allowed) implements ValidationRollupRule {
    @Override
    public List<String> check(ValidationRollup item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is expired", item.getCode())));
        }
        return new ArrayList<>();
    }
}
