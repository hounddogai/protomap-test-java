package com.acme.finance.credit.rating.batch;

import com.acme.finance.credit.exposure.allocation.ExposureException;
import com.acme.finance.credit.exposure.allocation.ExposureExceptionPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RatingProfileFromExceptionBridge {
    private RatingProfileFromExceptionBridge() {}

    public static Map<String, Double> summarizeExposureExceptionsForProfile(List<ExposureException> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ExposureException item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<RatingProfile> deriveRatingProfilesFromException(List<ExposureException> items) {
        List<RatingProfile> out = new ArrayList<>();
        for (ExposureException item : items) {
            RatingProfile derived = RatingProfiles.newRatingProfile(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String reconcileRatingProfile(RatingProfile item) {
        return ExposureExceptionPolicies.normalizeExposureExceptionCode(item.getCode());
    }
}
