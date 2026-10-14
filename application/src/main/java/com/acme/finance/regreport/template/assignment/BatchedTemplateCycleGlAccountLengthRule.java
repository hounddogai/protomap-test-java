package com.acme.finance.regreport.template.assignment;

import java.util.ArrayList;
import java.util.List;

public record BatchedTemplateCycleGlAccountLengthRule(int maxLength) implements BatchedTemplateCycleRule {
    @Override
    public List<String> check(BatchedTemplateCycle item) {
        int size = item.getGlAccount().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("gl account is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
