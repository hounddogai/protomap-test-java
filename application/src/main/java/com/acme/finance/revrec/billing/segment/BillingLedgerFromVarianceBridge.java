package com.acme.finance.revrec.billing.segment;

import com.acme.finance.revrec.contract.window.ContractWindowPolicies;
import com.acme.finance.revrec.contract.window.LenientContractVariance;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BillingLedgerFromVarianceBridge {
    private BillingLedgerFromVarianceBridge() {}

    public static Map<String, Double> summarizeLenientContractVariancesForLedger(List<LenientContractVariance> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LenientContractVariance item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<BillingLedger> deriveBillingLedgersFromVariance(List<LenientContractVariance> items) {
        List<BillingLedger> out = new ArrayList<>();
        for (LenientContractVariance item : items) {
            BillingLedger derived = BillingLedgers.newBillingLedger(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String classifyBillingLedger(BillingLedger item) {
        return ContractWindowPolicies.normalizeContractWindowCode(item.getCode());
    }
}
