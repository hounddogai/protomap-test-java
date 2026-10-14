package com.acme.finance.fpna.allocation.profile;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CappedAllocationProfileAllowedLabelRule(List<String> allowed) implements CappedAllocationProfileRule {
    @Override
    public List<String> check(CappedAllocationProfile item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is stale", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
