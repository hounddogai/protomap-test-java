package com.acme.finance.spendctl.approvalchain.quota;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ApprovalChainQuotaViews {
    private ApprovalChainQuotaViews() {}

    public static ApprovalChainQuotaView toApprovalChainQuotaView(ApprovalChainQuota item) {
        return new ApprovalChainQuotaView(
                item.getCode(),
                item.getTitle(),
                Text.truncate(item.getCounterparty(), 64),
                Text.truncate(item.getCurrency(), 64),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                Text.truncate(item.getCountry(), 64),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ApprovalChainQuotaView> toApprovalChainQuotaViews(List<ApprovalChainQuota> items) {
        List<ApprovalChainQuotaView> views = new ArrayList<>();
        for (ApprovalChainQuota item : items) {
            views.add(toApprovalChainQuotaView(item));
        }
        return views;
    }

    public static double sumApprovalChainQuotaView(ApprovalChainQuotaView view) {
        double parsedRate = Double.parseDouble(view.rate());
        double parsedRatio = Double.parseDouble(view.ratio());
        return parsedRate + parsedRatio;
    }
}
