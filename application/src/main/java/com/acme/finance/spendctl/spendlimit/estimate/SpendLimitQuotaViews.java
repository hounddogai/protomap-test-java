package com.acme.finance.spendctl.spendlimit.estimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SpendLimitQuotaViews {
    private SpendLimitQuotaViews() {}

    public static SpendLimitQuotaView toSpendLimitQuotaView(SpendLimitQuota item) {
        return new SpendLimitQuotaView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getName(), 40),
                Text.truncate(item.getChecksum(), 64),
                item.getReviewer(),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Text.truncate(item.getExternalRef(), 40),
                item.getFiscalPeriod(),
                item.getSegment(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SpendLimitQuotaView> toSpendLimitQuotaViews(List<SpendLimitQuota> items) {
        List<SpendLimitQuotaView> views = new ArrayList<>();
        for (SpendLimitQuota item : items) {
            views.add(toSpendLimitQuotaView(item));
        }
        return views;
    }

    public static double sumSpendLimitQuotaView(SpendLimitQuotaView view) {
        double parsedMaximum = Double.parseDouble(view.maximumText());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimitText());
        return parsedMaximum + parsedApprovalLimit;
    }
}
