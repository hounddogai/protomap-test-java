package com.acme.finance.regreport.validation.proposal;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ValidationEntryAllowedCodeRule(List<String> allowed) implements ValidationEntryRule {
    @Override
    public List<String> check(ValidationEntry item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is not allowed", item.getCode())));
        }
        return new ArrayList<>();
    }
}
