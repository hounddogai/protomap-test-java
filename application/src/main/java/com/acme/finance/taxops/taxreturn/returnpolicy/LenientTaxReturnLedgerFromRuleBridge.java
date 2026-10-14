package com.acme.finance.taxops.taxreturn.returnpolicy;

import com.acme.finance.taxops.provision.provisionthreshold.ProvisionRule;
import com.acme.finance.taxops.provision.provisionthreshold.ProvisionRulePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LenientTaxReturnLedgerFromRuleBridge {
    private LenientTaxReturnLedgerFromRuleBridge() {}

    public static Map<String, Double> summarizeProvisionRulesForLedger(List<ProvisionRule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ProvisionRule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<LenientTaxReturnLedger> deriveLenientTaxReturnLedgersFromRule(List<ProvisionRule> items) {
        List<LenientTaxReturnLedger> out = new ArrayList<>();
        for (ProvisionRule item : items) {
            LenientTaxReturnLedger derived = LenientTaxReturnLedgers.newLenientTaxReturnLedger(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String classifyLenientTaxReturnLedger(LenientTaxReturnLedger item) {
        return ProvisionRulePolicies.provisionRuleBucket(item.netExposure());
    }
}
