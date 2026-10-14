package com.acme.finance.regreport.template.templatenotice;

import com.acme.finance.regreport.validation.request.ValidationRequest;
import com.acme.finance.regreport.validation.request.ValidationReviewPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PrimaryTemplateNoticeFromRequestBridge {
    private PrimaryTemplateNoticeFromRequestBridge() {}

    public static Map<String, Double> summarizeValidationRequestsForNotice(List<ValidationRequest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ValidationRequest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<PrimaryTemplateNotice> derivePrimaryTemplateNoticesFromRequest(List<ValidationRequest> items) {
        List<PrimaryTemplateNotice> out = new ArrayList<>();
        for (ValidationRequest item : items) {
            PrimaryTemplateNotice derived = PrimaryTemplateNotices.newPrimaryTemplateNotice(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String normalizePrimaryTemplateNotice(PrimaryTemplateNotice item) {
        return ValidationReviewPolicies.classifyValidationReview(item.measuredValue());
    }
}
