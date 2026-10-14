package com.acme.finance.fpna.headcountplan.tier;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class HeadcountPlanTierViews {
    private HeadcountPlanTierViews() {}

    public static HeadcountPlanTierView toHeadcountPlanTierView(HeadcountPlanTier item) {
        return new HeadcountPlanTierView(
                item.getCode(),
                Text.truncate(item.getTitle(), 120),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                item.getOwnerId(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Integer.toString(item.getWindowDays()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                item.getReviewer(),
                item.getLedgerCode(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<HeadcountPlanTierView> toHeadcountPlanTierViews(List<HeadcountPlanTier> items) {
        List<HeadcountPlanTierView> views = new ArrayList<>();
        for (HeadcountPlanTier item : items) {
            views.add(toHeadcountPlanTierView(item));
        }
        return views;
    }

    public static double sumHeadcountPlanTierView(HeadcountPlanTierView view) {
        double parsedRate = Double.parseDouble(view.rate());
        double parsedAmount = Double.parseDouble(view.amount());
        double parsedMinimum = Double.parseDouble(view.minimum());
        return parsedRate + parsedAmount + parsedMinimum;
    }
}
