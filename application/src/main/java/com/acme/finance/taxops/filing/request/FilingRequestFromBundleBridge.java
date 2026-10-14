package com.acme.finance.taxops.filing.request;

import com.acme.finance.taxops.taxlot.bundle.TaxLotAllocationPolicies;
import com.acme.finance.taxops.taxlot.bundle.TaxLotBundle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FilingRequestFromBundleBridge {
    private FilingRequestFromBundleBridge() {}

    public static Map<String, Double> summarizeTaxLotBundlesForRequest(List<TaxLotBundle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TaxLotBundle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<FilingRequest> deriveFilingRequestsFromBundle(List<TaxLotBundle> items) {
        List<FilingRequest> out = new ArrayList<>();
        for (TaxLotBundle item : items) {
            FilingRequest derived = FilingRequests.newFilingRequest(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double planFilingRequest(FilingRequest item) {
        return TaxLotAllocationPolicies.taxLotAllocationWeight(1, true);
    }
}
