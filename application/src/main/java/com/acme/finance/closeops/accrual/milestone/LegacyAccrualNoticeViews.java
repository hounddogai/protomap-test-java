package com.acme.finance.closeops.accrual.milestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyAccrualNoticeViews {
    private LegacyAccrualNoticeViews() {}

    public static LegacyAccrualNoticeView toLegacyAccrualNoticeView(LegacyAccrualNotice item) {
        return new LegacyAccrualNoticeView(
                item.getCode(),
                Text.truncate(item.getName(), 120),
                Integer.toString(item.getPriority()),
                item.getLocale(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.valueOf(item.isActive()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LegacyAccrualNoticeView> toLegacyAccrualNoticeViews(List<LegacyAccrualNotice> items) {
        List<LegacyAccrualNoticeView> views = new ArrayList<>();
        for (LegacyAccrualNotice item : items) {
            views.add(toLegacyAccrualNoticeView(item));
        }
        return views;
    }

    public static double sumLegacyAccrualNoticeView(LegacyAccrualNoticeView view) {
        int parsedPriority = Integer.parseInt(view.priority());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        return (double) parsedPriority + parsedTaxRate + parsedFloorValue;
    }
}
