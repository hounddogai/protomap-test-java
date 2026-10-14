package com.acme.finance.taxops.taxreturn.draft;

import com.acme.finance.taxops.provision.request.RollingProvisionAssignment;
import com.acme.finance.taxops.provision.request.RollingProvisionAssignmentPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TaxReturnExceptionFromAssignmentBridge {
    private TaxReturnExceptionFromAssignmentBridge() {}

    public static Map<String, Double> summarizeRollingProvisionAssignmentsForException(List<RollingProvisionAssignment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RollingProvisionAssignment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<TaxReturnException> deriveTaxReturnExceptionsFromAssignment(List<RollingProvisionAssignment> items) {
        List<TaxReturnException> out = new ArrayList<>();
        for (RollingProvisionAssignment item : items) {
            TaxReturnException derived = TaxReturnExceptions.newTaxReturnException(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String scoreTaxReturnException(TaxReturnException item) {
        return RollingProvisionAssignmentPolicies.rollingProvisionAssignmentBucket(item.measuredValue());
    }
}
