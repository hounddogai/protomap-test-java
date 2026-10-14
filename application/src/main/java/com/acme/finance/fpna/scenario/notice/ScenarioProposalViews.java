package com.acme.finance.fpna.scenario.notice;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScenarioProposalViews {
    private ScenarioProposalViews() {}

    public static ScenarioProposalView toScenarioProposalView(ScenarioProposal item) {
        return new ScenarioProposalView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                Integer.toString(item.getEndsAt()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Integer.toString(item.getWindowDays()),
                item.getTitle(),
                Integer.toString(item.getQuantity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScenarioProposalView> toScenarioProposalViews(List<ScenarioProposal> items) {
        List<ScenarioProposalView> views = new ArrayList<>();
        for (ScenarioProposal item : items) {
            views.add(toScenarioProposalView(item));
        }
        return views;
    }

    public static double sumScenarioProposalView(ScenarioProposalView view) {
        double parsedDiscount = Double.parseDouble(view.discount());
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        return parsedDiscount + (double) parsedEndsAt + parsedApprovalLimit;
    }
}
