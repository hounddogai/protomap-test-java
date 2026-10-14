package com.acme.finance.fpna.variance.variancemanifest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record VarianceScheduleAllowedCodeRule(List<String> allowed) implements VarianceScheduleRule {
    @Override
    public List<String> check(VarianceSchedule item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is blocked", item.getCode())));
        }
        return new ArrayList<>();
    }
}
