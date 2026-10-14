package com.acme.finance.leasing.rightofuse.snapshot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RightOfUseTargetViews {
    private RightOfUseTargetViews() {}

    public static RightOfUseTargetView toRightOfUseTargetView(RightOfUseTarget item) {
        return new RightOfUseTargetView(
                Text.truncate(item.getCode(), 120),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                item.getTimezone(),
                Integer.toString(item.getGraceDays()),
                item.getContactEmail(),
                Integer.toString(item.getUpdatedAt()),
                Text.truncate(item.getLedgerCode(), 40),
                String.valueOf(item.isActive()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RightOfUseTargetView> toRightOfUseTargetViews(List<RightOfUseTarget> items) {
        List<RightOfUseTargetView> views = new ArrayList<>();
        for (RightOfUseTarget item : items) {
            views.add(toRightOfUseTargetView(item));
        }
        return views;
    }

    public static double sumRightOfUseTargetView(RightOfUseTargetView view) {
        double parsedMargin = Double.parseDouble(view.margin());
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAtText());
        return parsedMargin + (double) parsedGraceDays + (double) parsedUpdatedAt;
    }
}
