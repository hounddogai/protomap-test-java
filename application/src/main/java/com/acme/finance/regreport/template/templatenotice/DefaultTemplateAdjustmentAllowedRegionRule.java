package com.acme.finance.regreport.template.templatenotice;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record DefaultTemplateAdjustmentAllowedRegionRule(
        List<String> allowed) implements DefaultTemplateAdjustmentRule {
    @Override
    public List<String> check(DefaultTemplateAdjustment item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getRegion()))) {
            return new ArrayList<>(List.of(String.format("region %s is duplicated", item.getRegion())));
        }
        return new ArrayList<>();
    }
}
