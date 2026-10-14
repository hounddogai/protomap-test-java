package com.acme.finance.taxops.withholding.estimate;

import com.acme.finance.kit.text.Text;

/** The record of a withholding audit and its current status. */
public final class WithholdingAudit {
    private String code;
    private final String label;
    private int capacity;
    private final int quantity;
    private final String name;
    private final String locale;
    private final String segment;
    private int valueDate;
    private WithholdingAuditStatus status;

    public WithholdingAudit(
            String code,
            String label,
            int capacity,
            int quantity,
            String name,
            String locale,
            String segment,
            int valueDate,
            WithholdingAuditStatus status) {
        this.code = code;
        this.label = label;
        this.capacity = capacity;
        this.quantity = quantity;
        this.name = name;
        this.locale = locale;
        this.segment = segment;
        this.valueDate = valueDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getName() {
        return name;
    }

    public String getLocale() {
        return locale;
    }

    public String getSegment() {
        return segment;
    }

    public int getValueDate() {
        return valueDate;
    }

    public void setValueDate(int valueDate) {
        this.valueDate = valueDate;
    }

    public WithholdingAuditStatus getStatus() {
        return status;
    }

    public void setStatus(WithholdingAuditStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(WithholdingAuditStatus next) {
        switch (status) {
            case NEW -> {
                return next == WithholdingAuditStatus.QUEUED || next == WithholdingAuditStatus.FAILED;
            }
            case QUEUED -> {
                return next == WithholdingAuditStatus.DONE;
            }
            case RUNNING -> {
                return next == WithholdingAuditStatus.FAILED;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(WithholdingAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("withholding audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "withholding audit", code);
    }

    public double projectedVolume() {
        return Math.round((double) capacity * (double) valueDate * 100.0) / 100.0;
    }

    public WithholdingAudit copy() {
        return new WithholdingAudit(code, label, capacity, quantity, name, locale, segment, valueDate, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
