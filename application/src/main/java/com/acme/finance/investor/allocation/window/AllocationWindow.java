package com.acme.finance.investor.allocation.window;

import com.acme.finance.kit.text.Text;

/** One allocation window, with what the planners need to act on it. */
public final class AllocationWindow {
    private final String code;
    private String name;
    private final String invoiceRef;
    private final int valueDate;
    private String source;
    private AllocationWindowStatus status;

    public AllocationWindow(
            String code,
            String name,
            String invoiceRef,
            int valueDate,
            String source,
            AllocationWindowStatus status) {
        this.code = code;
        this.name = name;
        this.invoiceRef = invoiceRef;
        this.valueDate = valueDate;
        this.source = source;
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

    public int getValueDate() {
        return valueDate;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public AllocationWindowStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationWindowStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AllocationWindowStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == AllocationWindowStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(AllocationWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "allocation window", code);
    }

    public double measuredValue() {
        return (double) valueDate;
    }

    public AllocationWindow copy() {
        return new AllocationWindow(code, name, invoiceRef, valueDate, source, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
