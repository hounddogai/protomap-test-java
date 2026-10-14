package com.acme.finance.credit.creditline.target;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RollingCreditLineBatchAllowedDescriptionRule(List<String> allowed) implements RollingCreditLineBatchRule {
    @Override
    public List<String> check(RollingCreditLineBatch item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getDescription()))) {
            return new ArrayList<>(List.of(String.format("description %s is too long", item.getDescription())));
        }
        return new ArrayList<>();
    }
}
