package com.acme.finance.credit.covenant.cycle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CovenantNoticeViews {
    private CovenantNoticeViews() {}

    public static CovenantNoticeView toCovenantNoticeView(CovenantNotice item) {
        return new CovenantNoticeView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                item.getCategory(),
                item.getUnit(),
                item.getCostCenter(),
                item.getCountry(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CovenantNoticeView> toCovenantNoticeViews(List<CovenantNotice> items) {
        List<CovenantNoticeView> views = new ArrayList<>();
        for (CovenantNotice item : items) {
            views.add(toCovenantNoticeView(item));
        }
        return views;
    }

    public static double sumCovenantNoticeView(CovenantNoticeView view) {
        double parsedPrincipal = Double.parseDouble(view.principal());
        return parsedPrincipal;
    }
}
