package com.acme.finance.regreport.template.exception;

import com.acme.finance.regreport.validation.profile.ValidationAssignmentPolicies;
import com.acme.finance.regreport.validation.profile.ValidationDigest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TemplateProposalFromDigestBridge {
    private TemplateProposalFromDigestBridge() {}

    public static Map<String, Double> summarizeValidationDigestsForProposal(List<ValidationDigest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ValidationDigest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<TemplateProposal> deriveTemplateProposalsFromDigest(List<ValidationDigest> items) {
        List<TemplateProposal> out = new ArrayList<>();
        for (ValidationDigest item : items) {
            TemplateProposal derived = TemplateProposals.newTemplateProposal(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String reconcileTemplateProposal(TemplateProposal item) {
        return ValidationAssignmentPolicies.normalizeValidationAssignmentCode(item.getCode());
    }
}
