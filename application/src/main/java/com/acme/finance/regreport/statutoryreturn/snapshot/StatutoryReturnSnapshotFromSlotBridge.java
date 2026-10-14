package com.acme.finance.regreport.statutoryreturn.snapshot;

import com.acme.finance.regreport.template.templateaudit.TemplateRequestPolicies;
import com.acme.finance.regreport.template.templateaudit.TemplateSlot;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StatutoryReturnSnapshotFromSlotBridge {
    private StatutoryReturnSnapshotFromSlotBridge() {}

    public static Map<String, Double> summarizeTemplateSlotsForSnapshot(List<TemplateSlot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TemplateSlot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<StatutoryReturnSnapshot> deriveStatutoryReturnSnapshotsFromSlot(List<TemplateSlot> items) {
        List<StatutoryReturnSnapshot> out = new ArrayList<>();
        for (TemplateSlot item : items) {
            StatutoryReturnSnapshot derived = StatutoryReturnSnapshots.newStatutoryReturnSnapshot(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String scoreStatutoryReturnSnapshot(StatutoryReturnSnapshot item) {
        return TemplateRequestPolicies.templateRequestBucket(item.netLoad());
    }
}
