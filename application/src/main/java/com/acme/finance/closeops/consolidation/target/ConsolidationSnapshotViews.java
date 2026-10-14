package com.acme.finance.closeops.consolidation.target;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ConsolidationSnapshotViews {
    private ConsolidationSnapshotViews() {}

    public static ConsolidationSnapshotView toConsolidationSnapshotView(ConsolidationSnapshot item) {
        return new ConsolidationSnapshotView(
                item.getCode(),
                Text.truncate(item.getLabel(), 80),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Text.truncate(item.getLocale(), 64),
                Text.truncate(item.getSource(), 40),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                Integer.toString(item.getVersion()),
                Integer.toString(item.getBookingDate()),
                Integer.toString(item.getCreatedAt()),
                Integer.toString(item.getDurationMinutes()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ConsolidationSnapshotView> toConsolidationSnapshotViews(List<ConsolidationSnapshot> items) {
        List<ConsolidationSnapshotView> views = new ArrayList<>();
        for (ConsolidationSnapshot item : items) {
            views.add(toConsolidationSnapshotView(item));
        }
        return views;
    }

    public static double sumConsolidationSnapshotView(ConsolidationSnapshotView view) {
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        double parsedAmount = Double.parseDouble(view.amountText());
        int parsedVersion = Integer.parseInt(view.version());
        return parsedApprovalLimit + parsedAmount + (double) parsedVersion;
    }
}
