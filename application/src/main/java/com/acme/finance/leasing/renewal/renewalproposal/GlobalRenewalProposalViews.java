package com.acme.finance.leasing.renewal.renewalproposal;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalRenewalProposalViews {
    private GlobalRenewalProposalViews() {}

    public static GlobalRenewalProposalView toGlobalRenewalProposalView(GlobalRenewalProposal item) {
        return new GlobalRenewalProposalView(
                Text.truncate(item.getCode(), 40),
                item.getName(),
                item.getCountry(),
                item.getRegion(),
                Text.truncate(item.getSource(), 120),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalRenewalProposalView> toGlobalRenewalProposalViews(List<GlobalRenewalProposal> items) {
        List<GlobalRenewalProposalView> views = new ArrayList<>();
        for (GlobalRenewalProposal item : items) {
            views.add(toGlobalRenewalProposalView(item));
        }
        return views;
    }

    public static double sumGlobalRenewalProposalView(GlobalRenewalProposalView view) {
        double parsedPrincipal = Double.parseDouble(view.principal());
        return parsedPrincipal;
    }
}
