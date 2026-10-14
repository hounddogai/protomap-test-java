package com.acme.finance.cashmgmt.sweep.slot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record SweepVarianceAllowedCodeRule(List<String> allowed) implements SweepVarianceRule {
    @Override
    public List<String> check(SweepVariance item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is below minimum", item.getCode())));
        }
        return new ArrayList<>();
    }
}
