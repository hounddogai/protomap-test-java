package com.acme.finance.investor.fund.fundsnapshot;

import com.acme.finance.kit.text.Text;

/** A strict fund snapshot as the fund team keeps it. */
public final class StrictFundSnapshot {
    private final String code;
    private String title;
    private final double principal;
    private int endsAt;
    private int priority;
    private String invoiceRef;
    private StrictFundSnapshotStatus status;

    public StrictFundSnapshot(
            String code,
            String title,
            double principal,
            int endsAt,
            int priority,
            String invoiceRef,
            StrictFundSnapshotStatus status) {
        this.code = code;
        this.title = title;
        this.principal = principal;
        this.endsAt = endsAt;
        this.priority = priority;
        this.invoiceRef = invoiceRef;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getPrincipal() {
        return principal;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public StrictFundSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(StrictFundSnapshotStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(StrictFundSnapshotStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case READY, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == StrictFundSnapshotStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(StrictFundSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict fund snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double netTotal() {
        return Math.round((principal - (double) endsAt) * 100.0) / 100.0;
    }

    public StrictFundSnapshot copy() {
        return new StrictFundSnapshot(code, title, principal, endsAt, priority, invoiceRef, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
