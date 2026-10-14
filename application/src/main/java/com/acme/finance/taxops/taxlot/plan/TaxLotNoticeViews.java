package com.acme.finance.taxops.taxlot.plan;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TaxLotNoticeViews {
    private TaxLotNoticeViews() {}

    public static TaxLotNoticeView toTaxLotNoticeView(TaxLotNotice item) {
        return new TaxLotNoticeView(
                Text.truncate(item.getCode(), 120),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                item.getChannel(),
                item.getSource(),
                Integer.toString(item.getTenorDays()),
                Integer.toString(item.getWindowDays()),
                Integer.toString(item.getSequence()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TaxLotNoticeView> toTaxLotNoticeViews(List<TaxLotNotice> items) {
        List<TaxLotNoticeView> views = new ArrayList<>();
        for (TaxLotNotice item : items) {
            views.add(toTaxLotNoticeView(item));
        }
        return views;
    }

    public static double sumTaxLotNoticeView(TaxLotNoticeView view) {
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimitText());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        return parsedApprovalLimit + (double) parsedTenorDays + (double) parsedWindowDays;
    }
}
