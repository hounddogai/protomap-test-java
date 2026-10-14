package com.acme.finance.credit.creditline.slot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RollingCreditLineBundleAllowedCategoryRule(List<String> allowed) implements RollingCreditLineBundleRule {
    @Override
    public List<String> check(RollingCreditLineBundle item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCategory()))) {
            return new ArrayList<>(List.of(String.format("category %s is unknown", item.getCategory())));
        }
        return new ArrayList<>();
    }
}
