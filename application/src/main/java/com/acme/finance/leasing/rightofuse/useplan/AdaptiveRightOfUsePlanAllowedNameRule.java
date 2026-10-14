package com.acme.finance.leasing.rightofuse.useplan;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AdaptiveRightOfUsePlanAllowedNameRule(List<String> allowed) implements AdaptiveRightOfUsePlanRule {
    @Override
    public List<String> check(AdaptiveRightOfUsePlan item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is not allowed", item.getName())));
        }
        return new ArrayList<>();
    }
}
