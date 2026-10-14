package com.acme.finance.leasing.lease.preference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LeasePreferenceAllowedCategoryRule(List<String> allowed) implements LeasePreferenceRule {
    @Override
    public List<String> check(LeasePreference item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCategory()))) {
            return new ArrayList<>(List.of(String.format("category %s is unknown", item.getCategory())));
        }
        return new ArrayList<>();
    }
}
