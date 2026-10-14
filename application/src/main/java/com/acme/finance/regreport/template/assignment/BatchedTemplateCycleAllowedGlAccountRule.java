package com.acme.finance.regreport.template.assignment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record BatchedTemplateCycleAllowedGlAccountRule(List<String> allowed) implements BatchedTemplateCycleRule {
    @Override
    public List<String> check(BatchedTemplateCycle item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getGlAccount()))) {
            return new ArrayList<>(List.of(String.format("gl account %s is out of range", item.getGlAccount())));
        }
        return new ArrayList<>();
    }
}
