package com.acme.finance.fpna.driver.overrideitem;

import com.acme.finance.fpna.scenario.template.ScenarioRequestPolicies;
import com.acme.finance.fpna.scenario.template.ScenarioTemplate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DriverNoticeFromTemplateBridge {
    private DriverNoticeFromTemplateBridge() {}

    public static Map<String, Double> summarizeScenarioTemplatesForNotice(List<ScenarioTemplate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ScenarioTemplate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<DriverNotice> deriveDriverNoticesFromTemplate(List<ScenarioTemplate> items) {
        List<DriverNotice> out = new ArrayList<>();
        for (ScenarioTemplate item : items) {
            DriverNotice derived = DriverNotices.newDriverNotice(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double planDriverNotice(DriverNotice item) {
        return ScenarioRequestPolicies.scenarioRequestWeight(6, true);
    }
}
