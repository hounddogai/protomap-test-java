package com.acme.finance.revrec.deferral.notice;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DeferralNoticeViews {
    private DeferralNoticeViews() {}

    public static DeferralNoticeView toDeferralNoticeView(DeferralNotice item) {
        return new DeferralNoticeView(
                Text.truncate(item.getCode(), 80),
                item.getLabel(),
                item.getCategory(),
                Text.truncate(item.getUnit(), 120),
                String.valueOf(item.isPinned()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DeferralNoticeView> toDeferralNoticeViews(List<DeferralNotice> items) {
        List<DeferralNoticeView> views = new ArrayList<>();
        for (DeferralNotice item : items) {
            views.add(toDeferralNoticeView(item));
        }
        return views;
    }

    public static double sumDeferralNoticeView(DeferralNoticeView view) {
        double parsedBudget = Double.parseDouble(view.budget());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        return parsedBudget + parsedFxRate + parsedTaxRate;
    }
}
