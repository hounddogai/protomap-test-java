package com.acme.finance.leasing.rightofuse.preference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LegacyRightOfUsePreferenceAllowedNameRule(
        List<String> allowed) implements LegacyRightOfUsePreferenceRule {
    @Override
    public List<String> check(LegacyRightOfUsePreference item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is expired", item.getName())));
        }
        return new ArrayList<>();
    }
}
