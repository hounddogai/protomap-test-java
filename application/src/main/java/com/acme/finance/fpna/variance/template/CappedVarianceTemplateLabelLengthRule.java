package com.acme.finance.fpna.variance.template;

import java.util.ArrayList;
import java.util.List;

public record CappedVarianceTemplateLabelLengthRule(int maxLength) implements CappedVarianceTemplateRule {
    @Override
    public List<String> check(CappedVarianceTemplate item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
