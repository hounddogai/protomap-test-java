package com.acme.finance.spendctl.spendlimit.target;

import com.acme.finance.spendctl.receipt.agreement.ReceiptCheckpoint;
import com.acme.finance.spendctl.receipt.agreement.ScheduledReceiptAgreementPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SpendLimitRecordFromCheckpointBridge {
    private SpendLimitRecordFromCheckpointBridge() {}

    public static Map<String, Double> summarizeReceiptCheckpointsForRecord(List<ReceiptCheckpoint> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ReceiptCheckpoint item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<SpendLimitRecord> deriveSpendLimitRecordsFromCheckpoint(List<ReceiptCheckpoint> items) {
        List<SpendLimitRecord> out = new ArrayList<>();
        for (ReceiptCheckpoint item : items) {
            SpendLimitRecord derived = SpendLimitRecords.newSpendLimitRecord(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String reconcileSpendLimitRecord(SpendLimitRecord item) {
        return ScheduledReceiptAgreementPolicies.scheduledReceiptAgreementBucket(item.measuredValue());
    }
}
