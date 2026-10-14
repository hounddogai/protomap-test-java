package com.acme.finance.revrec.billing.billingsnapshot;

import com.acme.finance.kit.text.Text;

/** A legacy billing snapshot. Its code is unique within a tenant. */
public final class LegacyBillingSnapshot {
    private String code;
    private String title;
    private final boolean archived;
    private String counterparty;
    private final int attempts;
    private final double minimum;
    private int updatedAt;
    private final String source;
    private LegacyBillingSnapshotStatus status;

    public LegacyBillingSnapshot(
            String code,
            String title,
            boolean archived,
            String counterparty,
            int attempts,
            double minimum,
            int updatedAt,
            String source,
            LegacyBillingSnapshotStatus status) {
        this.code = code;
        this.title = title;
        this.archived = archived;
        this.counterparty = counterparty;
        this.attempts = attempts;
        this.minimum = minimum;
        this.updatedAt = updatedAt;
        this.source = source;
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

    public boolean isArchived() {
        return archived;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public int getAttempts() {
        return attempts;
    }

    public double getMinimum() {
        return minimum;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getSource() {
        return source;
    }

    public LegacyBillingSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyBillingSnapshotStatus status) {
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

    public boolean canMoveTo(LegacyBillingSnapshotStatus next) {
        switch (status) {
            case CREATED -> {
                return next == LegacyBillingSnapshotStatus.VALIDATED || next == LegacyBillingSnapshotStatus.RETIRED;
            }
            case VALIDATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == LegacyBillingSnapshotStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(LegacyBillingSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy billing snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "legacy billing snapshot", code);
    }

    public double projectedVolume() {
        return Math.round(((double) updatedAt - (double) attempts) * 100.0) / 100.0;
    }

    public LegacyBillingSnapshot copy() {
        return new LegacyBillingSnapshot(
                code,
                title,
                archived,
                counterparty,
                attempts,
                minimum,
                updatedAt,
                source,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
