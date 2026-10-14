package com.acme.finance.investor.fund.summary;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One fund window, with what the planners need to act on it. */
public final class FundWindow {
    private final String code;
    private String label;
    private final boolean active;
    private String invoiceRef;
    private final Map<String, String> attributes;
    private final int tenorDays;
    private FundWindowStatus status;

    public FundWindow(
            String code,
            String label,
            boolean active,
            String invoiceRef,
            Map<String, String> attributes,
            int tenorDays,
            FundWindowStatus status) {
        this.code = code;
        this.label = label;
        this.active = active;
        this.invoiceRef = invoiceRef;
        this.attributes = attributes;
        this.tenorDays = tenorDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public boolean isActive() {
        return active;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public FundWindowStatus getStatus() {
        return status;
    }

    public void setStatus(FundWindowStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(FundWindowStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == FundWindowStatus.REVOKED || next == FundWindowStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == FundWindowStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(FundWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fund window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "fund window", code);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double measuredValue() {
        return (double) tenorDays;
    }

    public FundWindow copy() {
        return new FundWindow(code, label, active, invoiceRef, attributes, tenorDays, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
