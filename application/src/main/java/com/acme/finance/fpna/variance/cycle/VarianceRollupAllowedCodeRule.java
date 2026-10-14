package com.acme.finance.fpna.variance.cycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record VarianceRollupAllowedCodeRule(List<String> allowed) implements VarianceRollupRule {
    @Override
    public List<String> check(VarianceRollup item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is missing", item.getCode())));
        }
        return new ArrayList<>();
    }
}
