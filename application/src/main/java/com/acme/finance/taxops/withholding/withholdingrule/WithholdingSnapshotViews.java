package com.acme.finance.taxops.withholding.withholdingrule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WithholdingSnapshotViews {
    private WithholdingSnapshotViews() {}

    public static WithholdingSnapshotView toWithholdingSnapshotView(WithholdingSnapshot item) {
        return new WithholdingSnapshotView(
                item.getCode(),
                Text.truncate(item.getTitle(), 120),
                Integer.toString(item.getVersion()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                Text.truncate(item.getReviewer(), 80),
                item.getFiscalPeriod(),
                item.getLocale(),
                item.getCostCenter(),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                Integer.toString(item.getBatchSize()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WithholdingSnapshotView> toWithholdingSnapshotViews(List<WithholdingSnapshot> items) {
        List<WithholdingSnapshotView> views = new ArrayList<>();
        for (WithholdingSnapshot item : items) {
            views.add(toWithholdingSnapshotView(item));
        }
        return views;
    }

    public static double sumWithholdingSnapshotView(WithholdingSnapshotView view) {
        int parsedVersion = Integer.parseInt(view.version());
        double parsedRatio = Double.parseDouble(view.ratio());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimitText());
        return (double) parsedVersion + parsedRatio + parsedApprovalLimit;
    }
}
