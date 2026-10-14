package com.acme.finance.regreport.template.item;

import java.util.ArrayList;
import java.util.List;

public record TemplateManifestRatioRangeRule(double min, double max) implements TemplateManifestRule {
    @Override
    public List<String> check(TemplateManifest item) {
        double value = item.getRatio();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("ratio %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("ratio %s is above %s", value, max));
        }
        return problems;
    }
}
