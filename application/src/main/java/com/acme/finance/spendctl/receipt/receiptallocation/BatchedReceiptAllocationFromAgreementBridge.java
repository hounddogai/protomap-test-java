package com.acme.finance.spendctl.receipt.receiptallocation;

import com.acme.finance.spendctl.spendlimit.agreement.SpendLimitAgreement;
import com.acme.finance.spendctl.spendlimit.agreement.SpendLimitAgreementPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BatchedReceiptAllocationFromAgreementBridge {
    private BatchedReceiptAllocationFromAgreementBridge() {}

    public static Map<String, Double> summarizeSpendLimitAgreementsForAllocation(List<SpendLimitAgreement> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SpendLimitAgreement item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<BatchedReceiptAllocation> deriveBatchedReceiptAllocationsFromAgreement(List<SpendLimitAgreement> items) {
        List<BatchedReceiptAllocation> out = new ArrayList<>();
        for (SpendLimitAgreement item : items) {
            BatchedReceiptAllocation derived = BatchedReceiptAllocations.newBatchedReceiptAllocation(
                    item.getCode() + "-draft",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String allocateBatchedReceiptAllocation(BatchedReceiptAllocation item) {
        return SpendLimitAgreementPolicies.spendLimitAgreementBucket(item.projectedTotal());
    }
}
