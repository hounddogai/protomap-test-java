package com.acme.finance.credit.exposure.policy;

import com.acme.finance.credit.creditline.recorditem.CreditLineRecord;
import com.acme.finance.credit.creditline.recorditem.CreditLineRecordPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ManualExposurePolicyFromRecordBridge {
    private ManualExposurePolicyFromRecordBridge() {}

    public static Map<String, Double> summarizeCreditLineRecordsForPolicy(List<CreditLineRecord> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CreditLineRecord item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveVolume(), Double::sum);
        }
        return totals;
    }

    public static List<ManualExposurePolicy> deriveManualExposurePoliciesFromRecord(List<CreditLineRecord> items) {
        List<ManualExposurePolicy> out = new ArrayList<>();
        for (CreditLineRecord item : items) {
            ManualExposurePolicy derived = ManualExposurePolicies.newManualExposurePolicy(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String planManualExposurePolicy(ManualExposurePolicy item) {
        return CreditLineRecordPolicies.normalizeCreditLineRecordCode(item.getCode());
    }
}
