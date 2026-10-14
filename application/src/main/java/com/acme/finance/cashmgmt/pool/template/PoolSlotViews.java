package com.acme.finance.cashmgmt.pool.template;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PoolSlotViews {
    private PoolSlotViews() {}

    public static PoolSlotView toPoolSlotView(PoolSlot item) {
        return new PoolSlotView(
                item.getCode(),
                item.getTitle(),
                item.getCostCenter(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                Integer.toString(item.getEndsAt()),
                Text.truncate(item.getOwnerId(), 64),
                item.getSegment(),
                Text.truncate(item.getPhone(), 64),
                Integer.toString(item.getGraceDays()),
                item.getExternalRef(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PoolSlotView> toPoolSlotViews(List<PoolSlot> items) {
        List<PoolSlotView> views = new ArrayList<>();
        for (PoolSlot item : items) {
            views.add(toPoolSlotView(item));
        }
        return views;
    }

    public static double sumPoolSlotView(PoolSlotView view) {
        double parsedRate = Double.parseDouble(view.rateText());
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        int parsedGraceDays = Integer.parseInt(view.graceDaysText());
        return parsedRate + (double) parsedEndsAt + (double) parsedGraceDays;
    }
}
