package com.acme.finance.spendctl.vendorspend.request;

import com.acme.finance.spendctl.approvalchain.request.CappedApprovalChainRequest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class VendorSpendRequestFromRequestBridge {
    private VendorSpendRequestFromRequestBridge() {}

    public static Map<String, Double> summarizeCappedApprovalChainRequestsForRequest(List<CappedApprovalChainRequest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CappedApprovalChainRequest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<VendorSpendRequest> deriveVendorSpendRequestsFromRequest(List<CappedApprovalChainRequest> items) {
        List<VendorSpendRequest> out = new ArrayList<>();
        for (CappedApprovalChainRequest item : items) {
            VendorSpendRequest derived = VendorSpendRequests.newVendorSpendRequest(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }
}
