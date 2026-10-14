package com.acme.finance.credit.covenant.covenantrecord;

import com.acme.finance.credit.creditline.checkpoint.CreditLineException;
import com.acme.finance.credit.creditline.checkpoint.CreditLineExceptionPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CovenantAdjustmentFromExceptionBridge {
    private CovenantAdjustmentFromExceptionBridge() {}

    public static Map<String, Double> summarizeCreditLineExceptionsForAdjustment(List<CreditLineException> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CreditLineException item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<CovenantAdjustment> deriveCovenantAdjustmentsFromException(List<CreditLineException> items) {
        List<CovenantAdjustment> out = new ArrayList<>();
        for (CreditLineException item : items) {
            CovenantAdjustment derived = CovenantAdjustments.newCovenantAdjustment(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String scoreCovenantAdjustment(CovenantAdjustment item) {
        return CreditLineExceptionPolicies.normalizeCreditLineExceptionCode(item.getCode());
    }
}
