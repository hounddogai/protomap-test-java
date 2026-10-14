package com.acme.finance.revrec.schedule.metric;

import com.acme.finance.kit.text.Text;

/** The record of a capped schedule bundle and its current status. */
public final class CappedScheduleBundle {
    private String code;
    private String title;
    private String description;
    private int revision;
    private String invoiceRef;
    private CappedScheduleBundleStatus status;

    public CappedScheduleBundle(
            String code,
            String title,
            String description,
            int revision,
            String invoiceRef,
            CappedScheduleBundleStatus status) {
        this.code = code;
        this.title = title;
        this.description = description;
        this.revision = revision;
        this.invoiceRef = invoiceRef;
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

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public CappedScheduleBundleStatus getStatus() {
        return status;
    }

    public void setStatus(CappedScheduleBundleStatus status) {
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

    public boolean canMoveTo(CappedScheduleBundleStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == CappedScheduleBundleStatus.REOPENED || next == CappedScheduleBundleStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == CappedScheduleBundleStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(CappedScheduleBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped schedule bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double measuredValue() {
        return (double) revision;
    }

    public CappedScheduleBundle copy() {
        return new CappedScheduleBundle(code, title, description, revision, invoiceRef, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
