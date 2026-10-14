package com.acme.finance.taxops.withholding.milestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PrimaryWithholdingMilestoneViews {
    private PrimaryWithholdingMilestoneViews() {}

    public static PrimaryWithholdingMilestoneView toPrimaryWithholdingMilestoneView(PrimaryWithholdingMilestone item) {
        return new PrimaryWithholdingMilestoneView(
                item.getCode(),
                item.getLabel(),
                item.getEntityCode(),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                Text.truncate(item.getCountry(), 80),
                Integer.toString(item.getLimit()),
                Text.truncate(item.getGlAccount(), 80),
                Integer.toString(item.getStartsAt()),
                item.getInvoiceRef(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PrimaryWithholdingMilestoneView> toPrimaryWithholdingMilestoneViews(List<PrimaryWithholdingMilestone> items) {
        List<PrimaryWithholdingMilestoneView> views = new ArrayList<>();
        for (PrimaryWithholdingMilestone item : items) {
            views.add(toPrimaryWithholdingMilestoneView(item));
        }
        return views;
    }

    public static double sumPrimaryWithholdingMilestoneView(PrimaryWithholdingMilestoneView view) {
        double parsedRatio = Double.parseDouble(view.ratioText());
        int parsedLimit = Integer.parseInt(view.limit());
        int parsedStartsAt = Integer.parseInt(view.startsAtText());
        return parsedRatio + (double) parsedLimit + (double) parsedStartsAt;
    }
}
