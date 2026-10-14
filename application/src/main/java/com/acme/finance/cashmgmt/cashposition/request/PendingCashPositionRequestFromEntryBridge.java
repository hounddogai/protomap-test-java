package com.acme.finance.cashmgmt.cashposition.request;

import com.acme.finance.cashmgmt.bankstatement.draft.BankStatementAgreementPolicies;
import com.acme.finance.cashmgmt.bankstatement.draft.BankStatementEntry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PendingCashPositionRequestFromEntryBridge {
    private PendingCashPositionRequestFromEntryBridge() {}

    public static Map<String, Double> summarizeBankStatementEntriesForRequest(List<BankStatementEntry> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BankStatementEntry item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<PendingCashPositionRequest> derivePendingCashPositionRequestsFromEntry(List<BankStatementEntry> items) {
        List<PendingCashPositionRequest> out = new ArrayList<>();
        for (BankStatementEntry item : items) {
            PendingCashPositionRequest derived = PendingCashPositionRequests.newPendingCashPositionRequest(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String resolvePendingCashPositionRequest(PendingCashPositionRequest item) {
        return BankStatementAgreementPolicies.classifyBankStatementAgreement(item.netVolume());
    }
}
