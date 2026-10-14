package com.acme.finance.leasing.rightofuse.allocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record WeightedRightOfUseDraftAllowedLabelRule(List<String> allowed) implements WeightedRightOfUseDraftRule {
    @Override
    public List<String> check(WeightedRightOfUseDraft item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is not allowed", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
