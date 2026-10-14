package com.acme.finance.credit.limitbreach.checkpoint;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualLimitBreachProposalViews {
    private ManualLimitBreachProposalViews() {}

    public static ManualLimitBreachProposalView toManualLimitBreachProposalView(ManualLimitBreachProposal item) {
        return new ManualLimitBreachProposalView(
                item.getCode(),
                item.getLabel(),
                Text.truncate(item.getGlAccount(), 40),
                Text.truncate(item.getCostCenter(), 120),
                item.getChecksum(),
                item.getUnit(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Integer.toString(item.getVersion()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ManualLimitBreachProposalView> toManualLimitBreachProposalViews(List<ManualLimitBreachProposal> items) {
        List<ManualLimitBreachProposalView> views = new ArrayList<>();
        for (ManualLimitBreachProposal item : items) {
            views.add(toManualLimitBreachProposalView(item));
        }
        return views;
    }

    public static double sumManualLimitBreachProposalView(ManualLimitBreachProposalView view) {
        double parsedAmount = Double.parseDouble(view.amount());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        int parsedVersion = Integer.parseInt(view.version());
        return parsedAmount + parsedFloorValue + (double) parsedVersion;
    }
}
