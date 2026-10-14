package com.acme.finance.regreport.validation.proposal;

import com.acme.finance.regreport.template.allocation.AdaptiveTemplateSlot;
import com.acme.finance.regreport.template.allocation.AdaptiveTemplateSlotPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ValidationProposalFromSlotBridge {
    private ValidationProposalFromSlotBridge() {}

    public static Map<String, Double> summarizeAdaptiveTemplateSlotsForProposal(List<AdaptiveTemplateSlot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AdaptiveTemplateSlot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedValue(), Double::sum);
        }
        return totals;
    }

    public static List<ValidationProposal> deriveValidationProposalsFromSlot(List<AdaptiveTemplateSlot> items) {
        List<ValidationProposal> out = new ArrayList<>();
        for (AdaptiveTemplateSlot item : items) {
            ValidationProposal derived = ValidationProposals.newValidationProposal(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String classifyValidationProposalExtra(ValidationProposal item) {
        return AdaptiveTemplateSlotPolicies.classifyAdaptiveTemplateSlot(item.measuredValue());
    }
}
