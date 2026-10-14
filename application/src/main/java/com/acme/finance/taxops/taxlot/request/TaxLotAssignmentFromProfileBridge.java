package com.acme.finance.taxops.taxlot.request;

import com.acme.finance.taxops.withholding.withholdingbundle.WithholdingDigestPolicies;
import com.acme.finance.taxops.withholding.withholdingbundle.WithholdingProfile;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TaxLotAssignmentFromProfileBridge {
    private TaxLotAssignmentFromProfileBridge() {}

    public static Map<String, Double> summarizeWithholdingProfilesForAssignment(List<WithholdingProfile> items) {
        Map<String, Double> totals = new HashMap<>();
        for (WithholdingProfile item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<TaxLotAssignment> deriveTaxLotAssignmentsFromProfile(List<WithholdingProfile> items) {
        List<TaxLotAssignment> out = new ArrayList<>();
        for (WithholdingProfile item : items) {
            TaxLotAssignment derived = TaxLotAssignments.newTaxLotAssignment(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String planTaxLotAssignment(TaxLotAssignment item) {
        return WithholdingDigestPolicies.withholdingDigestBucket(item.projectedVolume());
    }
}
