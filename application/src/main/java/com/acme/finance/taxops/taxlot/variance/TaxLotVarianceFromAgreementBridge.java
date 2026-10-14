package com.acme.finance.taxops.taxlot.variance;

import com.acme.finance.taxops.withholding.slot.WithholdingAgreement;
import com.acme.finance.taxops.withholding.slot.WithholdingEstimatePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TaxLotVarianceFromAgreementBridge {
    private TaxLotVarianceFromAgreementBridge() {}

    public static Map<String, Double> summarizeWithholdingAgreementsForVariance(List<WithholdingAgreement> items) {
        Map<String, Double> totals = new HashMap<>();
        for (WithholdingAgreement item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netTotal(), Double::sum);
        }
        return totals;
    }

    public static List<TaxLotVariance> deriveTaxLotVariancesFromAgreement(List<WithholdingAgreement> items) {
        List<TaxLotVariance> out = new ArrayList<>();
        for (WithholdingAgreement item : items) {
            TaxLotVariance derived = TaxLotVariances.newTaxLotVariance(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String classifyTaxLotVariance(TaxLotVariance item) {
        return WithholdingEstimatePolicies.withholdingEstimateBucket(item.adjustedValue());
    }
}
