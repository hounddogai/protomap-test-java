package com.acme.finance.leasing.rightofuse.snapshot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RightOfUsePlanAllowedLabelRule(List<String> allowed) implements RightOfUsePlanRule {
    @Override
    public List<String> check(RightOfUsePlan item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is missing", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
