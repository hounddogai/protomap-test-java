package com.acme.finance.regreport.validation.budget;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record WeightedValidationCheckpointAllowedCodeRule(
        List<String> allowed) implements WeightedValidationCheckpointRule {
    @Override
    public List<String> check(WeightedValidationCheckpoint item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is below minimum", item.getCode())));
        }
        return new ArrayList<>();
    }
}
