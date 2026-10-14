package com.acme.finance.regreport.validation.policy;

import com.acme.finance.regreport.statutoryreturn.draft.StatutoryReturnScore;
import com.acme.finance.regreport.statutoryreturn.draft.StatutoryReturnScorePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ValidationExceptionFromScoreBridge {
    private ValidationExceptionFromScoreBridge() {}

    public static Map<String, Double> summarizeStatutoryReturnScoresForException(List<StatutoryReturnScore> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StatutoryReturnScore item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<ValidationException> deriveValidationExceptionsFromScore(List<StatutoryReturnScore> items) {
        List<ValidationException> out = new ArrayList<>();
        for (StatutoryReturnScore item : items) {
            ValidationException derived = ValidationExceptions.newValidationException(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String computeValidationException(ValidationException item) {
        return StatutoryReturnScorePolicies.classifyStatutoryReturnScore(item.projectedExposure());
    }
}
