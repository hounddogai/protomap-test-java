package com.acme.finance.taxops.provision.preference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ProvisionPreferenceAllowedTitleRule(List<String> allowed) implements ProvisionPreferenceRule {
    @Override
    public List<String> check(ProvisionPreference item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is above maximum", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
