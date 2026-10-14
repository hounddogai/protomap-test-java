package com.acme.finance.investor.commitment.allocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CommitmentAllocationViews {
    private CommitmentAllocationViews() {}

    public static CommitmentAllocationView toCommitmentAllocationView(CommitmentAllocation item) {
        return new CommitmentAllocationView(
                Text.truncate(item.getCode(), 80),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                item.getCounterparty(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.valueOf(item.isVisible()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CommitmentAllocationView> toCommitmentAllocationViews(List<CommitmentAllocation> items) {
        List<CommitmentAllocationView> views = new ArrayList<>();
        for (CommitmentAllocation item : items) {
            views.add(toCommitmentAllocationView(item));
        }
        return views;
    }

    public static double sumCommitmentAllocationView(CommitmentAllocationView view) {
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        double parsedFloorValue = Double.parseDouble(view.floorValueText());
        return parsedTaxRate + parsedFloorValue;
    }
}
