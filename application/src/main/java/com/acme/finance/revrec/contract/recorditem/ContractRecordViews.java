package com.acme.finance.revrec.contract.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ContractRecordViews {
    private ContractRecordViews() {}

    public static ContractRecordView toContractRecordView(ContractRecord item) {
        return new ContractRecordView(
                Text.truncate(item.getCode(), 120),
                item.getLabel(),
                item.getName(),
                item.getDescription(),
                item.getCostCenter(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                item.getChecksum(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ContractRecordView> toContractRecordViews(List<ContractRecord> items) {
        List<ContractRecordView> views = new ArrayList<>();
        for (ContractRecord item : items) {
            views.add(toContractRecordView(item));
        }
        return views;
    }

    public static double sumContractRecordView(ContractRecordView view) {
        double parsedRate = Double.parseDouble(view.rate());
        double parsedDiscount = Double.parseDouble(view.discount());
        return parsedRate + parsedDiscount;
    }
}
