package com.acme.finance.fpna.headcountplan.baseline;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class HeadcountPlanItemViews {
    private HeadcountPlanItemViews() {}

    public static HeadcountPlanItemView toHeadcountPlanItemView(HeadcountPlanItem item) {
        return new HeadcountPlanItemView(
                item.getCode(),
                Text.truncate(item.getTitle(), 120),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Text.truncate(item.getReviewer(), 80),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                item.getLabel(),
                item.getInvoiceRef(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<HeadcountPlanItemView> toHeadcountPlanItemViews(List<HeadcountPlanItem> items) {
        List<HeadcountPlanItemView> views = new ArrayList<>();
        for (HeadcountPlanItem item : items) {
            views.add(toHeadcountPlanItemView(item));
        }
        return views;
    }

    public static double sumHeadcountPlanItemView(HeadcountPlanItemView view) {
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        double parsedRate = Double.parseDouble(view.rate());
        return parsedApprovalLimit + parsedFloorValue + parsedRate;
    }
}
