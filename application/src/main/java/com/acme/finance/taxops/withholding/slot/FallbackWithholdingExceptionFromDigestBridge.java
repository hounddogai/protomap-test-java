package com.acme.finance.taxops.withholding.slot;

import com.acme.finance.taxops.provision.digest.ProvisionBudgetPolicies;
import com.acme.finance.taxops.provision.digest.ProvisionDigest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FallbackWithholdingExceptionFromDigestBridge {
    private FallbackWithholdingExceptionFromDigestBridge() {}

    public static Map<String, Double> summarizeProvisionDigestsForException(List<ProvisionDigest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ProvisionDigest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<FallbackWithholdingException> deriveFallbackWithholdingExceptionsFromDigest(List<ProvisionDigest> items) {
        List<FallbackWithholdingException> out = new ArrayList<>();
        for (ProvisionDigest item : items) {
            FallbackWithholdingException derived = FallbackWithholdingExceptions.newFallbackWithholdingException(
                    item.getCode() + "-draft",
                    item.label());
            out.add(derived);
        }
        return out;
    }

    public static double classifyFallbackWithholdingExceptionExtra(FallbackWithholdingException item) {
        return ProvisionBudgetPolicies.provisionBudgetWeight(1, true);
    }
}
