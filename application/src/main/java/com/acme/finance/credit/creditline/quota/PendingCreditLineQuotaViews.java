package com.acme.finance.credit.creditline.quota;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingCreditLineQuotaViews {
    private PendingCreditLineQuotaViews() {}

    public static PendingCreditLineQuotaView toPendingCreditLineQuotaView(PendingCreditLineQuota item) {
        return new PendingCreditLineQuotaView(
                item.getCode(),
                item.getName(),
                item.getRegion(),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.valueOf(item.isApproved()),
                Integer.toString(item.getRevision()),
                String.valueOf(item.isArchived()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                item.getTimezone(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingCreditLineQuotaView> toPendingCreditLineQuotaViews(List<PendingCreditLineQuota> items) {
        List<PendingCreditLineQuotaView> views = new ArrayList<>();
        for (PendingCreditLineQuota item : items) {
            views.add(toPendingCreditLineQuotaView(item));
        }
        return views;
    }

    public static double sumPendingCreditLineQuotaView(PendingCreditLineQuotaView view) {
        double parsedMaximum = Double.parseDouble(view.maximum());
        int parsedRevision = Integer.parseInt(view.revisionText());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        return parsedMaximum + (double) parsedRevision + parsedCeiling;
    }
}
