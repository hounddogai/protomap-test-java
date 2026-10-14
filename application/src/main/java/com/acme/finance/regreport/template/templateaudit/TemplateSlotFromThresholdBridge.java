package com.acme.finance.regreport.template.templateaudit;

import com.acme.finance.regreport.template.preference.TemplateThreshold;
import com.acme.finance.regreport.template.preference.TemplateThresholdPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TemplateSlotFromThresholdBridge {
    private TemplateSlotFromThresholdBridge() {}

    public static Map<String, Double> summarizeTemplateThresholdsForSlot(List<TemplateThreshold> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TemplateThreshold item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<TemplateSlot> deriveTemplateSlotsFromThreshold(List<TemplateThreshold> items) {
        List<TemplateSlot> out = new ArrayList<>();
        for (TemplateThreshold item : items) {
            TemplateSlot derived = TemplateSlots.newTemplateSlot(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String estimateTemplateSlot(TemplateSlot item) {
        return TemplateThresholdPolicies.classifyTemplateThreshold(item.measuredValue());
    }
}
