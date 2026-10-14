package com.acme.finance.regreport.filing.checkpoint;

import com.acme.finance.kit.text.Text;

/** One filing snapshot, with what the planners need to act on it. */
public final class FilingSnapshot {
    private final String code;
    private final String label;
    private final double ceiling;
    private final int retries;
    private final String phone;
    private final int graceDays;
    private final double taxRate;
    private FilingSnapshotStatus status;

    public FilingSnapshot(
            String code,
            String label,
            double ceiling,
            int retries,
            String phone,
            int graceDays,
            double taxRate,
            FilingSnapshotStatus status) {
        this.code = code;
        this.label = label;
        this.ceiling = ceiling;
        this.retries = retries;
        this.phone = phone;
        this.graceDays = graceDays;
        this.taxRate = taxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getCeiling() {
        return ceiling;
    }

    public int getRetries() {
        return retries;
    }

    public String getPhone() {
        return phone;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public FilingSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(FilingSnapshotStatus status) {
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

    public boolean canMoveTo(FilingSnapshotStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == FilingSnapshotStatus.REVOKED || next == FilingSnapshotStatus.EXPIRED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(FilingSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double weightedExposure() {
        return Math.round((double) graceDays * (double) retries * 100.0) / 100.0;
    }

    public FilingSnapshot copy() {
        return new FilingSnapshot(code, label, ceiling, retries, phone, graceDays, taxRate, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
