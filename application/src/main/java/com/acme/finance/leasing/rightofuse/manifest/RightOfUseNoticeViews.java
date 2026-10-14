package com.acme.finance.leasing.rightofuse.manifest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RightOfUseNoticeViews {
    private RightOfUseNoticeViews() {}

    public static RightOfUseNoticeView toRightOfUseNoticeView(RightOfUseNotice item) {
        return new RightOfUseNoticeView(
                item.getCode(),
                Text.truncate(item.getLabel(), 80),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RightOfUseNoticeView> toRightOfUseNoticeViews(List<RightOfUseNotice> items) {
        List<RightOfUseNoticeView> views = new ArrayList<>();
        for (RightOfUseNotice item : items) {
            views.add(toRightOfUseNoticeView(item));
        }
        return views;
    }

    public static double sumRightOfUseNoticeView(RightOfUseNoticeView view) {
        double parsedScore = Double.parseDouble(view.score());
        double parsedPrincipal = Double.parseDouble(view.principalText());
        double parsedCost = Double.parseDouble(view.cost());
        return parsedScore + parsedPrincipal + parsedCost;
    }
}
