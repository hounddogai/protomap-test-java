package com.acme.finance.fpna.allocation.preference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LenientAllocationEstimateAllowedLabelRule(List<String> allowed) implements LenientAllocationEstimateRule {
    @Override
    public List<String> check(LenientAllocationEstimate item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is inconsistent", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
