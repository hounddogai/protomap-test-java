package com.acme.finance.spendctl.receipt.cycle;

import com.acme.finance.spendctl.approvalchain.variance.ApprovalChainTargetPolicies;
import com.acme.finance.spendctl.approvalchain.variance.GlobalApprovalChainNotice;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DefaultReceiptCycleFromNoticeBridge {
    private DefaultReceiptCycleFromNoticeBridge() {}

    public static Map<String, Double> summarizeGlobalApprovalChainNoticesForCycle(List<GlobalApprovalChainNotice> items) {
        Map<String, Double> totals = new HashMap<>();
        for (GlobalApprovalChainNotice item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<DefaultReceiptCycle> deriveDefaultReceiptCyclesFromNotice(List<GlobalApprovalChainNotice> items) {
        List<DefaultReceiptCycle> out = new ArrayList<>();
        for (GlobalApprovalChainNotice item : items) {
            DefaultReceiptCycle derived = DefaultReceiptCycles.newDefaultReceiptCycle(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String matchDefaultReceiptCycle(DefaultReceiptCycle item) {
        return ApprovalChainTargetPolicies.approvalChainTargetBucket(item.projectedTotal());
    }
}
