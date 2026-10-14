package com.acme.finance.leasing.rightofuse.userollup;

import com.acme.finance.leasing.paymentschedule.request.PaymentScheduleManifestPolicies;
import com.acme.finance.leasing.paymentschedule.request.StrictPaymentScheduleRequest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ManualRightOfUseRollupFromRequestBridge {
    private ManualRightOfUseRollupFromRequestBridge() {}

    public static Map<String, Double> summarizeStrictPaymentScheduleRequestsForRollup(List<StrictPaymentScheduleRequest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StrictPaymentScheduleRequest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveLoad(), Double::sum);
        }
        return totals;
    }

    public static List<ManualRightOfUseRollup> deriveManualRightOfUseRollupsFromRequest(List<StrictPaymentScheduleRequest> items) {
        List<ManualRightOfUseRollup> out = new ArrayList<>();
        for (StrictPaymentScheduleRequest item : items) {
            ManualRightOfUseRollup derived = ManualRightOfUseRollups.newManualRightOfUseRollup(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String summarizeManualRightOfUseRollup(ManualRightOfUseRollup item) {
        return PaymentScheduleManifestPolicies.normalizePaymentScheduleManifestCode(item.getCode());
    }
}
