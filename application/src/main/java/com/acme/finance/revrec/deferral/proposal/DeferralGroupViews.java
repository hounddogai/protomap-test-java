package com.acme.finance.revrec.deferral.proposal;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DeferralGroupViews {
    private DeferralGroupViews() {}

    public static DeferralGroupView toDeferralGroupView(DeferralGroup item) {
        return new DeferralGroupView(
                item.getCode(),
                item.getName(),
                String.valueOf(item.isArchived()),
                item.getCounterparty(),
                Text.truncate(item.getEntityCode(), 40),
                Integer.toString(item.getGraceDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DeferralGroupView> toDeferralGroupViews(List<DeferralGroup> items) {
        List<DeferralGroupView> views = new ArrayList<>();
        for (DeferralGroup item : items) {
            views.add(toDeferralGroupView(item));
        }
        return views;
    }

    public static double sumDeferralGroupView(DeferralGroupView view) {
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        return (double) parsedGraceDays;
    }
}
