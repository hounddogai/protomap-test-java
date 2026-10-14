package com.acme.finance.leasing.rightofuse.tier;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RightOfUseOverrideAllowedCodeRule(List<String> allowed) implements RightOfUseOverrideRule {
    @Override
    public List<String> check(RightOfUseOverride item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is blocked", item.getCode())));
        }
        return new ArrayList<>();
    }
}
