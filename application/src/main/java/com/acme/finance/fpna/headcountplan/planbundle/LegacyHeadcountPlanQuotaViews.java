package com.acme.finance.fpna.headcountplan.planbundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyHeadcountPlanQuotaViews {
    private LegacyHeadcountPlanQuotaViews() {}

    public static LegacyHeadcountPlanQuotaView toLegacyHeadcountPlanQuotaView(LegacyHeadcountPlanQuota item) {
        return new LegacyHeadcountPlanQuotaView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                item.getCurrency(),
                Integer.toString(item.getDurationMinutes()),
                String.valueOf(item.isArchived()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Integer.toString(item.getUpdatedAt()),
                Text.truncate(item.getInvoiceRef(), 120),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LegacyHeadcountPlanQuotaView> toLegacyHeadcountPlanQuotaViews(List<LegacyHeadcountPlanQuota> items) {
        List<LegacyHeadcountPlanQuotaView> views = new ArrayList<>();
        for (LegacyHeadcountPlanQuota item : items) {
            views.add(toLegacyHeadcountPlanQuotaView(item));
        }
        return views;
    }

    public static double sumLegacyHeadcountPlanQuotaView(LegacyHeadcountPlanQuotaView view) {
        double parsedCost = Double.parseDouble(view.costText());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        double parsedMargin = Double.parseDouble(view.marginText());
        return parsedCost + parsedFxRate + parsedMargin;
    }
}
