package com.acme.finance.revrec.deferral.tier;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedDeferralTierViews {
    private CappedDeferralTierViews() {}

    public static CappedDeferralTierView toCappedDeferralTierView(CappedDeferralTier item) {
        return new CappedDeferralTierView(
                item.getCode(),
                Text.truncate(item.getLabel(), 80),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Text.truncate(item.getExternalRef(), 40),
                String.valueOf(item.isPinned()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CappedDeferralTierView> toCappedDeferralTierViews(List<CappedDeferralTier> items) {
        List<CappedDeferralTierView> views = new ArrayList<>();
        for (CappedDeferralTier item : items) {
            views.add(toCappedDeferralTierView(item));
        }
        return views;
    }

    public static double sumCappedDeferralTierView(CappedDeferralTierView view) {
        double parsedCost = Double.parseDouble(view.cost());
        return parsedCost;
    }
}
