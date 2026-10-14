package com.acme.finance.taxops.withholding.slot;

import com.acme.finance.taxops.taxreturn.metric.TaxReturnCycle;
import com.acme.finance.taxops.taxreturn.metric.TaxReturnCyclePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class WithholdingAgreementFromCycleBridge {
    private WithholdingAgreementFromCycleBridge() {}

    public static Map<String, Double> summarizeTaxReturnCyclesForAgreement(List<TaxReturnCycle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TaxReturnCycle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<WithholdingAgreement> deriveWithholdingAgreementsFromCycle(List<TaxReturnCycle> items) {
        List<WithholdingAgreement> out = new ArrayList<>();
        for (TaxReturnCycle item : items) {
            WithholdingAgreement derived = WithholdingAgreements.newWithholdingAgreement(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double planWithholdingAgreement(WithholdingAgreement item) {
        return TaxReturnCyclePolicies.taxReturnCycleWeight(9, true);
    }
}
