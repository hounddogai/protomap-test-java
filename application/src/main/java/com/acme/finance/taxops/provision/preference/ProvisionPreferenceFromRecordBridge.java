package com.acme.finance.taxops.provision.preference;

import com.acme.finance.taxops.taxreturn.metric.TaxReturnBatchPolicies;
import com.acme.finance.taxops.taxreturn.metric.TaxReturnRecord;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ProvisionPreferenceFromRecordBridge {
    private ProvisionPreferenceFromRecordBridge() {}

    public static Map<String, Double> summarizeTaxReturnRecordsForPreference(List<TaxReturnRecord> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TaxReturnRecord item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<ProvisionPreference> deriveProvisionPreferencesFromRecord(List<TaxReturnRecord> items) {
        List<ProvisionPreference> out = new ArrayList<>();
        for (TaxReturnRecord item : items) {
            ProvisionPreference derived = ProvisionPreferences.newProvisionPreference(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double rankProvisionPreference(ProvisionPreference item) {
        return TaxReturnBatchPolicies.taxReturnBatchWeight(4, true);
    }
}
