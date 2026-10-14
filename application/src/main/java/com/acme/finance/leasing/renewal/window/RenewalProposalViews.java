package com.acme.finance.leasing.renewal.window;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RenewalProposalViews {
    private RenewalProposalViews() {}

    public static RenewalProposalView toRenewalProposalView(RenewalProposal item) {
        return new RenewalProposalView(
                item.getCode(),
                Text.truncate(item.getLabel(), 120),
                Integer.toString(item.getCapacity()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                item.getCurrency(),
                Text.truncate(item.getGlAccount(), 80),
                Integer.toString(item.getExpiresAt()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                Integer.toString(item.getGraceDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RenewalProposalView> toRenewalProposalViews(List<RenewalProposal> items) {
        List<RenewalProposalView> views = new ArrayList<>();
        for (RenewalProposal item : items) {
            views.add(toRenewalProposalView(item));
        }
        return views;
    }

    public static double sumRenewalProposalView(RenewalProposalView view) {
        int parsedCapacity = Integer.parseInt(view.capacity());
        double parsedMargin = Double.parseDouble(view.margin());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        return (double) parsedCapacity + parsedMargin + (double) parsedExpiresAt;
    }
}
