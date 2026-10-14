package com.acme.finance.leasing.rightofuse.plan;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PrimaryRightOfUseOverrideAllowedPhoneRule(List<String> allowed) implements PrimaryRightOfUseOverrideRule {
    @Override
    public List<String> check(PrimaryRightOfUseOverride item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getPhone()))) {
            return new ArrayList<>(List.of(String.format("phone %s is above maximum", item.getPhone())));
        }
        return new ArrayList<>();
    }
}
