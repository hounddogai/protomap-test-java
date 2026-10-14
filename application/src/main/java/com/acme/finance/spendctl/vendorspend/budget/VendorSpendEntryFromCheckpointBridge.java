package com.acme.finance.spendctl.vendorspend.budget;

import com.acme.finance.spendctl.receipt.agreement.ReceiptCheckpoint;
import com.acme.finance.spendctl.receipt.agreement.ScheduledReceiptAgreementPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class VendorSpendEntryFromCheckpointBridge {
    private VendorSpendEntryFromCheckpointBridge() {}

    public static Map<String, Double> summarizeReceiptCheckpointsForEntry(List<ReceiptCheckpoint> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ReceiptCheckpoint item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<VendorSpendEntry> deriveVendorSpendEntriesFromCheckpoint(List<ReceiptCheckpoint> items) {
        List<VendorSpendEntry> out = new ArrayList<>();
        for (ReceiptCheckpoint item : items) {
            VendorSpendEntry derived = VendorSpendEntries.newVendorSpendEntry(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String assignVendorSpendEntry(VendorSpendEntry item) {
        return ScheduledReceiptAgreementPolicies.scheduledReceiptAgreementBucket(item.effectiveExposure());
    }
}
