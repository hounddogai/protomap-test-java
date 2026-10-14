package com.acme.finance.fpna.planversion.versionallocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TieredPlanVersionNoticeViews {
    private TieredPlanVersionNoticeViews() {}

    public static TieredPlanVersionNoticeView toTieredPlanVersionNoticeView(TieredPlanVersionNotice item) {
        return new TieredPlanVersionNoticeView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getBatchSize()),
                Text.truncate(item.getCostCenter(), 80),
                Integer.toString(item.getExpiresAt()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Text.truncate(item.getChecksum(), 64),
                Text.truncate(item.getSummary(), 40),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                item.getUnit(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TieredPlanVersionNoticeView> toTieredPlanVersionNoticeViews(List<TieredPlanVersionNotice> items) {
        List<TieredPlanVersionNoticeView> views = new ArrayList<>();
        for (TieredPlanVersionNotice item : items) {
            views.add(toTieredPlanVersionNoticeView(item));
        }
        return views;
    }

    public static double sumTieredPlanVersionNoticeView(TieredPlanVersionNoticeView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSizeText());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        return (double) parsedBatchSize + (double) parsedExpiresAt + parsedApprovalLimit;
    }
}
