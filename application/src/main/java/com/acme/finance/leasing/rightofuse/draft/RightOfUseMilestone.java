package com.acme.finance.leasing.rightofuse.draft;

import com.acme.finance.kit.text.Text;

/** A right of use milestone. Its code is unique within a tenant. */
public final class RightOfUseMilestone {
    private final String code;
    private final String title;
    private final boolean active;
    private final boolean archived;
    private double margin;
    private int graceDays;
    private final String invoiceRef;
    private RightOfUseMilestoneStatus status;

    public RightOfUseMilestone(
            String code,
            String title,
            boolean active,
            boolean archived,
            double margin,
            int graceDays,
            String invoiceRef,
            RightOfUseMilestoneStatus status) {
        this.code = code;
        this.title = title;
        this.active = active;
        this.archived = archived;
        this.margin = margin;
        this.graceDays = graceDays;
        this.invoiceRef = invoiceRef;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public boolean isActive() {
        return active;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public void setGraceDays(int graceDays) {
        this.graceDays = graceDays;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public RightOfUseMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(RightOfUseMilestoneStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RightOfUseMilestoneStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == RightOfUseMilestoneStatus.PENDING || next == RightOfUseMilestoneStatus.SUSPENDED;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == RightOfUseMilestoneStatus.SUSPENDED || next == RightOfUseMilestoneStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == RightOfUseMilestoneStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(RightOfUseMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("right of use milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "right of use milestone", code);
    }

    public double effectiveExposure() {
        return Math.round((margin + (double) graceDays) * 100.0) / 100.0;
    }

    public RightOfUseMilestone copy() {
        return new RightOfUseMilestone(code, title, active, archived, margin, graceDays, invoiceRef, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
