package com.acme.finance.investor.capitalcall.estimate;

import com.acme.finance.kit.text.Text;

/** A capital call cycle as the capital call team keeps it. */
public final class CapitalCallCycle {
    private final String code;
    private String name;
    private String invoiceRef;
    private final String category;
    private final double threshold;
    private CapitalCallCycleStatus status;

    public CapitalCallCycle(
            String code,
            String name,
            String invoiceRef,
            String category,
            double threshold,
            CapitalCallCycleStatus status) {
        this.code = code;
        this.name = name;
        this.invoiceRef = invoiceRef;
        this.category = category;
        this.threshold = threshold;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public String getCategory() {
        return category;
    }

    public double getThreshold() {
        return threshold;
    }

    public CapitalCallCycleStatus getStatus() {
        return status;
    }

    public void setStatus(CapitalCallCycleStatus status) {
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

    public boolean canMoveTo(CapitalCallCycleStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == CapitalCallCycleStatus.PUBLISHED;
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

    public void moveTo(CapitalCallCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capital call cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "capital call cycle", code);
    }

    public double measuredValue() {
        return threshold;
    }

    public CapitalCallCycle copy() {
        return new CapitalCallCycle(code, name, invoiceRef, category, threshold, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
