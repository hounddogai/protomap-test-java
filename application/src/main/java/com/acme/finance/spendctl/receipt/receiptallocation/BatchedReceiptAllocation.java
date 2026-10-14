package com.acme.finance.spendctl.receipt.receiptallocation;

import com.acme.finance.kit.text.Text;

/** A batched receipt allocation as the receipt team keeps it. */
public final class BatchedReceiptAllocation {
    private final String code;
    private final String name;
    private final int retries;
    private final String source;
    private final int valueDate;
    private final double weight;
    private final String costCenter;
    private final int tenorDays;
    private final String invoiceRef;
    private final String label;
    private final String summary;
    private BatchedReceiptAllocationStatus status;

    public BatchedReceiptAllocation(
            String code,
            String name,
            int retries,
            String source,
            int valueDate,
            double weight,
            String costCenter,
            int tenorDays,
            String invoiceRef,
            String label,
            String summary,
            BatchedReceiptAllocationStatus status) {
        this.code = code;
        this.name = name;
        this.retries = retries;
        this.source = source;
        this.valueDate = valueDate;
        this.weight = weight;
        this.costCenter = costCenter;
        this.tenorDays = tenorDays;
        this.invoiceRef = invoiceRef;
        this.label = label;
        this.summary = summary;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getRetries() {
        return retries;
    }

    public String getSource() {
        return source;
    }

    public int getValueDate() {
        return valueDate;
    }

    public double getWeight() {
        return weight;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public String getLabel() {
        return label;
    }

    public String getSummary() {
        return summary;
    }

    public BatchedReceiptAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedReceiptAllocationStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(BatchedReceiptAllocationStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(BatchedReceiptAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched receipt allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "batched receipt allocation", code);
    }

    public double projectedTotal() {
        return Math.round((weight + (double) valueDate) * 100.0) / 100.0;
    }

    public BatchedReceiptAllocation copy() {
        return new BatchedReceiptAllocation(
                code,
                name,
                retries,
                source,
                valueDate,
                weight,
                costCenter,
                tenorDays,
                invoiceRef,
                label,
                summary,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
