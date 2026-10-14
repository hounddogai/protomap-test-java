package com.acme.finance.revrec.contract.baseline;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ContractNoticeViews {
    private ContractNoticeViews() {}

    public static ContractNoticeView toContractNoticeView(ContractNotice item) {
        return new ContractNoticeView(
                item.getCode(),
                item.getName(),
                Text.truncate(item.getCounterparty(), 40),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                Text.truncate(item.getExternalRef(), 80),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ContractNoticeView> toContractNoticeViews(List<ContractNotice> items) {
        List<ContractNoticeView> views = new ArrayList<>();
        for (ContractNotice item : items) {
            views.add(toContractNoticeView(item));
        }
        return views;
    }

    public static double sumContractNoticeView(ContractNoticeView view) {
        double parsedRatio = Double.parseDouble(view.ratioText());
        return parsedRatio;
    }
}
