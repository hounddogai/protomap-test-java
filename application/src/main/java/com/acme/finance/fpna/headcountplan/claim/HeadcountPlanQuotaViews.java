package com.acme.finance.fpna.headcountplan.claim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class HeadcountPlanQuotaViews {
    private HeadcountPlanQuotaViews() {}

    public static HeadcountPlanQuotaView toHeadcountPlanQuotaView(HeadcountPlanQuota item) {
        return new HeadcountPlanQuotaView(
                item.getCode(),
                item.getTitle(),
                item.getCurrency(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                Integer.toString(item.getBatchSize()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.valueOf(item.isVisible()),
                Text.truncate(item.getSource(), 64),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<HeadcountPlanQuotaView> toHeadcountPlanQuotaViews(List<HeadcountPlanQuota> items) {
        List<HeadcountPlanQuotaView> views = new ArrayList<>();
        for (HeadcountPlanQuota item : items) {
            views.add(toHeadcountPlanQuotaView(item));
        }
        return views;
    }

    public static double sumHeadcountPlanQuotaView(HeadcountPlanQuotaView view) {
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        double parsedThreshold = Double.parseDouble(view.thresholdText());
        return parsedTaxRate + (double) parsedBatchSize + parsedThreshold;
    }
}
