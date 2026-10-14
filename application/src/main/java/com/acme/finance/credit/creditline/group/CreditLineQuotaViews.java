package com.acme.finance.credit.creditline.group;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CreditLineQuotaViews {
    private CreditLineQuotaViews() {}

    public static CreditLineQuotaView toCreditLineQuotaView(CreditLineQuota item) {
        return new CreditLineQuotaView(
                item.getCode(),
                item.getTitle(),
                String.valueOf(item.isApproved()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                Text.truncate(item.getCounterparty(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CreditLineQuotaView> toCreditLineQuotaViews(List<CreditLineQuota> items) {
        List<CreditLineQuotaView> views = new ArrayList<>();
        for (CreditLineQuota item : items) {
            views.add(toCreditLineQuotaView(item));
        }
        return views;
    }

    public static double sumCreditLineQuotaView(CreditLineQuotaView view) {
        double parsedFxRate = Double.parseDouble(view.fxRate());
        double parsedScore = Double.parseDouble(view.score());
        double parsedDiscount = Double.parseDouble(view.discountText());
        return parsedFxRate + parsedScore + parsedDiscount;
    }
}
