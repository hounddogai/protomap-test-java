package com.acme.finance.revrec.deferral.tier;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedDeferralMilestoneViews {
    private CappedDeferralMilestoneViews() {}

    public static CappedDeferralMilestoneView toCappedDeferralMilestoneView(CappedDeferralMilestone item) {
        return new CappedDeferralMilestoneView(
                Text.truncate(item.getCode(), 40),
                Text.truncate(item.getLabel(), 120),
                item.getTitle(),
                Integer.toString(item.getCreatedAt()),
                Integer.toString(item.getValueDate()),
                Integer.toString(item.getCapacity()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                item.getDescription(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CappedDeferralMilestoneView> toCappedDeferralMilestoneViews(List<CappedDeferralMilestone> items) {
        List<CappedDeferralMilestoneView> views = new ArrayList<>();
        for (CappedDeferralMilestone item : items) {
            views.add(toCappedDeferralMilestoneView(item));
        }
        return views;
    }

    public static double sumCappedDeferralMilestoneView(CappedDeferralMilestoneView view) {
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        int parsedValueDate = Integer.parseInt(view.valueDateText());
        int parsedCapacity = Integer.parseInt(view.capacityText());
        return (double) parsedCreatedAt + (double) parsedValueDate + (double) parsedCapacity;
    }
}
