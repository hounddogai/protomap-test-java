package com.acme.finance.regreport.statutoryreturn.returnestimate;

import com.acme.finance.regreport.template.allocation.AdaptiveTemplateSlot;
import com.acme.finance.regreport.template.allocation.AdaptiveTemplateTierPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StrictStatutoryReturnLedgerFromSlotBridge {
    private StrictStatutoryReturnLedgerFromSlotBridge() {}

    public static Map<String, Double> summarizeAdaptiveTemplateSlotsForLedger(List<AdaptiveTemplateSlot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AdaptiveTemplateSlot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedValue(), Double::sum);
        }
        return totals;
    }

    public static List<StrictStatutoryReturnLedger> deriveStrictStatutoryReturnLedgersFromSlot(List<AdaptiveTemplateSlot> items) {
        List<StrictStatutoryReturnLedger> out = new ArrayList<>();
        for (AdaptiveTemplateSlot item : items) {
            StrictStatutoryReturnLedger derived = StrictStatutoryReturnLedgers.newStrictStatutoryReturnLedger(
                    item.getCode() + "-plan",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String estimateStrictStatutoryReturnLedger(StrictStatutoryReturnLedger item) {
        return AdaptiveTemplateTierPolicies.normalizeAdaptiveTemplateTierCode(item.getCode());
    }
}
