package com.acme.finance.cashmgmt.sweep.score;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SweepProposalViews {
    private SweepProposalViews() {}

    public static SweepProposalView toSweepProposalView(SweepProposal item) {
        return new SweepProposalView(
                item.getCode(),
                item.getTitle(),
                item.getDescription(),
                Text.truncate(item.getNotes(), 120),
                item.getContactEmail(),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SweepProposalView> toSweepProposalViews(List<SweepProposal> items) {
        List<SweepProposalView> views = new ArrayList<>();
        for (SweepProposal item : items) {
            views.add(toSweepProposalView(item));
        }
        return views;
    }

    public static double sumSweepProposalView(SweepProposalView view) {
        double parsedMaximum = Double.parseDouble(view.maximumText());
        double parsedAmount = Double.parseDouble(view.amountText());
        double parsedRatio = Double.parseDouble(view.ratioText());
        return parsedMaximum + parsedAmount + parsedRatio;
    }
}
