package com.acme.finance.investor.fund.snapshot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FundSnapshotViews {
    private FundSnapshotViews() {}

    public static FundSnapshotView toFundSnapshotView(FundSnapshot item) {
        return new FundSnapshotView(
                item.getCode(),
                Text.truncate(item.getLabel(), 120),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Integer.toString(item.getUpdatedAt()),
                Integer.toString(item.getQuantity()),
                Integer.toString(item.getSequence()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FundSnapshotView> toFundSnapshotViews(List<FundSnapshot> items) {
        List<FundSnapshotView> views = new ArrayList<>();
        for (FundSnapshot item : items) {
            views.add(toFundSnapshotView(item));
        }
        return views;
    }

    public static double sumFundSnapshotView(FundSnapshotView view) {
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        int parsedQuantity = Integer.parseInt(view.quantityText());
        return parsedApprovalLimit + (double) parsedUpdatedAt + (double) parsedQuantity;
    }
}
