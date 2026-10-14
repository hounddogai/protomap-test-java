package com.acme.finance.fpna.variance.group;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record VarianceExceptionAllowedLabelRule(List<String> allowed) implements VarianceExceptionRule {
    @Override
    public List<String> check(VarianceException item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is duplicated", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
