package com.acme.finance.revrec.performanceobligation.window;

import com.acme.finance.revrec.performanceobligation.template.PerformanceObligationTemplate;
import com.acme.finance.revrec.performanceobligation.template.PerformanceObligationTemplatePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PerformanceObligationWindowFromTemplateBridge {
    private PerformanceObligationWindowFromTemplateBridge() {}

    public static Map<String, Double> summarizePerformanceObligationTemplatesForWindow(List<PerformanceObligationTemplate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PerformanceObligationTemplate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<PerformanceObligationWindow> derivePerformanceObligationWindowsFromTemplate(List<PerformanceObligationTemplate> items) {
        List<PerformanceObligationWindow> out = new ArrayList<>();
        for (PerformanceObligationTemplate item : items) {
            PerformanceObligationWindow derived = PerformanceObligationWindows.newPerformanceObligationWindow(
                    item.getCode() + "-plan",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String balancePerformanceObligationWindow(PerformanceObligationWindow item) {
        return PerformanceObligationTemplatePolicies.normalizePerformanceObligationTemplateCode(item.getCode());
    }
}
