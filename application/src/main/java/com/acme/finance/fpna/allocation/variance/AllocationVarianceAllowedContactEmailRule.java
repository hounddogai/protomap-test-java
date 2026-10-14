package com.acme.finance.fpna.allocation.variance;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AllocationVarianceAllowedContactEmailRule(List<String> allowed) implements AllocationVarianceRule {
    @Override
    public List<String> check(AllocationVariance item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getContactEmail()))) {
            return new ArrayList<>(List.of(String.format("contact email %s is expired", item.getContactEmail())));
        }
        return new ArrayList<>();
    }
}
