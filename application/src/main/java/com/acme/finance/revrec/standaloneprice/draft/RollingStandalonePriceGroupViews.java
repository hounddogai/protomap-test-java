package com.acme.finance.revrec.standaloneprice.draft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RollingStandalonePriceGroupViews {
    private RollingStandalonePriceGroupViews() {}

    public static RollingStandalonePriceGroupView toRollingStandalonePriceGroupView(RollingStandalonePriceGroup item) {
        return new RollingStandalonePriceGroupView(
                item.getCode(),
                item.getTitle(),
                String.valueOf(item.isVisible()),
                Integer.toString(item.getGraceDays()),
                item.getOwnerId(),
                Integer.toString(item.getStartsAt()),
                Text.truncate(item.getPhone(), 40),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                Integer.toString(item.getValueDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RollingStandalonePriceGroupView> toRollingStandalonePriceGroupViews(List<RollingStandalonePriceGroup> items) {
        List<RollingStandalonePriceGroupView> views = new ArrayList<>();
        for (RollingStandalonePriceGroup item : items) {
            views.add(toRollingStandalonePriceGroupView(item));
        }
        return views;
    }

    public static double sumRollingStandalonePriceGroupView(RollingStandalonePriceGroupView view) {
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        int parsedStartsAt = Integer.parseInt(view.startsAtText());
        double parsedCeiling = Double.parseDouble(view.ceilingText());
        return (double) parsedGraceDays + (double) parsedStartsAt + parsedCeiling;
    }
}
