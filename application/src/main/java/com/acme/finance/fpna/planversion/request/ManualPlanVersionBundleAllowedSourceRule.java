package com.acme.finance.fpna.planversion.request;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ManualPlanVersionBundleAllowedSourceRule(List<String> allowed) implements ManualPlanVersionBundleRule {
    @Override
    public List<String> check(ManualPlanVersionBundle item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getSource()))) {
            return new ArrayList<>(List.of(String.format("source %s is below minimum", item.getSource())));
        }
        return new ArrayList<>();
    }
}
