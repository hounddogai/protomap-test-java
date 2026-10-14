package com.acme.finance.regreport.submission.threshold;

import com.acme.finance.regreport.submission.exception.StrictSubmissionException;
import com.acme.finance.regreport.submission.exception.StrictSubmissionExceptionPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DefaultSubmissionSegmentFromExceptionBridge {
    private DefaultSubmissionSegmentFromExceptionBridge() {}

    public static Map<String, Double> summarizeStrictSubmissionExceptionsForSegment(List<StrictSubmissionException> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StrictSubmissionException item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedValue(), Double::sum);
        }
        return totals;
    }

    public static List<DefaultSubmissionSegment> deriveDefaultSubmissionSegmentsFromException(List<StrictSubmissionException> items) {
        List<DefaultSubmissionSegment> out = new ArrayList<>();
        for (StrictSubmissionException item : items) {
            DefaultSubmissionSegment derived = DefaultSubmissionSegments.newDefaultSubmissionSegment(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String resolveDefaultSubmissionSegment(DefaultSubmissionSegment item) {
        return StrictSubmissionExceptionPolicies.strictSubmissionExceptionBucket(item.projectedValue());
    }
}
