package com.acme.finance.leasing.rightofuse.useplan;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PrimaryRightOfUseQuotaViews {
    private PrimaryRightOfUseQuotaViews() {}

    public static PrimaryRightOfUseQuotaView toPrimaryRightOfUseQuotaView(PrimaryRightOfUseQuota item) {
        return new PrimaryRightOfUseQuotaView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getLabel(), 64),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Text.truncate(item.getSummary(), 64),
                item.getEntityCode(),
                item.getCounterparty(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                item.getGlAccount(),
                String.valueOf(item.isApproved()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PrimaryRightOfUseQuotaView> toPrimaryRightOfUseQuotaViews(List<PrimaryRightOfUseQuota> items) {
        List<PrimaryRightOfUseQuotaView> views = new ArrayList<>();
        for (PrimaryRightOfUseQuota item : items) {
            views.add(toPrimaryRightOfUseQuotaView(item));
        }
        return views;
    }

    public static double sumPrimaryRightOfUseQuotaView(PrimaryRightOfUseQuotaView view) {
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        return parsedInterestRate + parsedFxRate;
    }
}
