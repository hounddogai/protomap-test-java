package com.acme.finance.taxops.withholding.schedule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record BatchedWithholdingThresholdAllowedCodeRule(
        List<String> allowed) implements BatchedWithholdingThresholdRule {
    @Override
    public List<String> check(BatchedWithholdingThreshold item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is unknown", item.getCode())));
        }
        return new ArrayList<>();
    }
}
