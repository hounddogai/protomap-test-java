package com.acme.finance.taxops.taxreturn.assignment;

import com.acme.finance.taxops.taxreturn.window.GlobalTaxReturnPolicy;
import com.acme.finance.taxops.taxreturn.window.LegacyTaxReturnRecordPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TaxReturnAgreementFromPolicyBridge {
    private TaxReturnAgreementFromPolicyBridge() {}

    public static Map<String, Double> summarizeGlobalTaxReturnPoliciesForAgreement(List<GlobalTaxReturnPolicy> items) {
        Map<String, Double> totals = new HashMap<>();
        for (GlobalTaxReturnPolicy item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<TaxReturnAgreement> deriveTaxReturnAgreementsFromPolicy(List<GlobalTaxReturnPolicy> items) {
        List<TaxReturnAgreement> out = new ArrayList<>();
        for (GlobalTaxReturnPolicy item : items) {
            TaxReturnAgreement derived = TaxReturnAgreements.newTaxReturnAgreement(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String splitTaxReturnAgreement(TaxReturnAgreement item) {
        return LegacyTaxReturnRecordPolicies.normalizeLegacyTaxReturnRecordCode(item.getCode());
    }
}
