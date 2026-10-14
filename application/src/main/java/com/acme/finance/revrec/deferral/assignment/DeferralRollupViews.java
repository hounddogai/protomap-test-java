package com.acme.finance.revrec.deferral.assignment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DeferralRollupViews {
    private DeferralRollupViews() {}

    public static DeferralRollupView toDeferralRollupView(DeferralRollup item) {
        return new DeferralRollupView(
                Text.truncate(item.getCode(), 120),
                item.getLabel(),
                item.getNotes(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                item.getSegment(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DeferralRollupView> toDeferralRollupViews(List<DeferralRollup> items) {
        List<DeferralRollupView> views = new ArrayList<>();
        for (DeferralRollup item : items) {
            views.add(toDeferralRollupView(item));
        }
        return views;
    }

    public static double sumDeferralRollupView(DeferralRollupView view) {
        double parsedPrincipal = Double.parseDouble(view.principal());
        return parsedPrincipal;
    }
}
