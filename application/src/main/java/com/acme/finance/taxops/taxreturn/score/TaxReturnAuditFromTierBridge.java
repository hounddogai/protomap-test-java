package com.acme.finance.taxops.taxreturn.score;

import com.acme.finance.taxops.taxlot.tier.TaxLotAgreementPolicies;
import com.acme.finance.taxops.taxlot.tier.TaxLotTier;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TaxReturnAuditFromTierBridge {
    private TaxReturnAuditFromTierBridge() {}

    public static Map<String, Double> summarizeTaxLotTiersForAudit(List<TaxLotTier> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TaxLotTier item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<TaxReturnAudit> deriveTaxReturnAuditsFromTier(List<TaxLotTier> items) {
        List<TaxReturnAudit> out = new ArrayList<>();
        for (TaxLotTier item : items) {
            TaxReturnAudit derived = TaxReturnAudits.newTaxReturnAudit(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double splitTaxReturnAudit(TaxReturnAudit item) {
        return TaxLotAgreementPolicies.taxLotAgreementWeight(7, true);
    }
}
