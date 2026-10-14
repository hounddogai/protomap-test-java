package com.acme.finance.credit.collateral.digest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CollateralNoticeViews {
    private CollateralNoticeViews() {}

    public static CollateralNoticeView toCollateralNoticeView(CollateralNotice item) {
        return new CollateralNoticeView(
                Text.truncate(item.getCode(), 80),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                Text.truncate(item.getTimezone(), 120),
                Integer.toString(item.getPriority()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CollateralNoticeView> toCollateralNoticeViews(List<CollateralNotice> items) {
        List<CollateralNoticeView> views = new ArrayList<>();
        for (CollateralNotice item : items) {
            views.add(toCollateralNoticeView(item));
        }
        return views;
    }

    public static double sumCollateralNoticeView(CollateralNoticeView view) {
        double parsedAmount = Double.parseDouble(view.amount());
        int parsedPriority = Integer.parseInt(view.priorityText());
        return parsedAmount + (double) parsedPriority;
    }
}
