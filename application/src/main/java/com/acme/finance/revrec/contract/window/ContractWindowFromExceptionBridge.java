package com.acme.finance.revrec.contract.window;

import com.acme.finance.revrec.deferral.reservation.DeferralException;
import com.acme.finance.revrec.deferral.reservation.DeferralExceptionPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ContractWindowFromExceptionBridge {
    private ContractWindowFromExceptionBridge() {}

    public static Map<String, Double> summarizeDeferralExceptionsForWindow(List<DeferralException> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DeferralException item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<ContractWindow> deriveContractWindowsFromException(List<DeferralException> items) {
        List<ContractWindow> out = new ArrayList<>();
        for (DeferralException item : items) {
            ContractWindow derived = ContractWindows.newContractWindow(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String mergeContractWindow(ContractWindow item) {
        return DeferralExceptionPolicies.deferralExceptionBucket(item.adjustedTotal());
    }
}
