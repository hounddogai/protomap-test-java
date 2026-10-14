package com.acme.finance.cashmgmt.sweep.profile;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record SweepProfileAllowedCodeRule(List<String> allowed) implements SweepProfileRule {
    @Override
    public List<String> check(SweepProfile item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is below minimum", item.getCode())));
        }
        return new ArrayList<>();
    }
}
