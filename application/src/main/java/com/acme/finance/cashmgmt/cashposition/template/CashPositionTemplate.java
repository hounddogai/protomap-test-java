package com.acme.finance.cashmgmt.cashposition.template;

import com.acme.finance.kit.text.Text;

/** A cash position template. Its code is unique within a tenant. */
public final class CashPositionTemplate {
    private String code;
    private final String title;
    private String summary;
    private final String invoiceRef;
    private final boolean pinned;
    private int priority;
    private CashPositionTemplateStatus status;

    public CashPositionTemplate(
            String code,
            String title,
            String summary,
            String invoiceRef,
            boolean pinned,
            int priority,
            CashPositionTemplateStatus status) {
        this.code = code;
        this.title = title;
        this.summary = summary;
        this.invoiceRef = invoiceRef;
        this.pinned = pinned;
        this.priority = priority;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public CashPositionTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(CashPositionTemplateStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CashPositionTemplateStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == CashPositionTemplateStatus.REOPENED;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CashPositionTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("cash position template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "cash position template", code);
    }

    public double measuredValue() {
        return (double) priority;
    }

    public CashPositionTemplate copy() {
        return new CashPositionTemplate(code, title, summary, invoiceRef, pinned, priority, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
