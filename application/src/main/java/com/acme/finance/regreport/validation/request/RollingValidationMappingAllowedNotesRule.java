package com.acme.finance.regreport.validation.request;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RollingValidationMappingAllowedNotesRule(List<String> allowed) implements RollingValidationMappingRule {
    @Override
    public List<String> check(RollingValidationMapping item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getNotes()))) {
            return new ArrayList<>(List.of(String.format("notes %s is unknown", item.getNotes())));
        }
        return new ArrayList<>();
    }
}
