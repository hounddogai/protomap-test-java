package com.acme.finance.fpna.driver.tier;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PrimaryDriverOverrideAllowedLabelRule(List<String> allowed) implements PrimaryDriverOverrideRule {
    @Override
    public List<String> check(PrimaryDriverOverride item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is above maximum", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
