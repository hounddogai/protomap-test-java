package com.acme.finance.revrec.billing.snapshot;

import com.acme.finance.kit.text.Text;

/** A capped billing snapshot as the billing team keeps it. */
public final class CappedBillingSnapshot {
    private String code;
    private String title;
    private int revision;
    private final double fxRate;
    private final double amount;
    private CappedBillingSnapshotStatus status;

    public CappedBillingSnapshot(
            String code,
            String title,
            int revision,
            double fxRate,
            double amount,
            CappedBillingSnapshotStatus status) {
        this.code = code;
        this.title = title;
        this.revision = revision;
        this.fxRate = fxRate;
        this.amount = amount;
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

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getFxRate() {
        return fxRate;
    }

    public double getAmount() {
        return amount;
    }

    public CappedBillingSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(CappedBillingSnapshotStatus status) {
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

    public boolean canMoveTo(CappedBillingSnapshotStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case READY, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == CappedBillingSnapshotStatus.DRAINING || next == CappedBillingSnapshotStatus.STOPPED;
            }
            case READY -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == CappedBillingSnapshotStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(CappedBillingSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped billing snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double projectedTotal() {
        return Math.round((amount + (double) revision) * 100.0) / 100.0;
    }

    public CappedBillingSnapshot copy() {
        return new CappedBillingSnapshot(code, title, revision, fxRate, amount, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
