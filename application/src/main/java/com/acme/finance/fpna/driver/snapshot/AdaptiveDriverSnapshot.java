package com.acme.finance.fpna.driver.snapshot;

import com.acme.finance.kit.text.Text;

/** The record of a adaptive driver snapshot and its current status. */
public final class AdaptiveDriverSnapshot {
    private final String code;
    private String title;
    private int updatedAt;
    private final String locale;
    private final int batchSize;
    private final int createdAt;
    private double ceiling;
    private AdaptiveDriverSnapshotStatus status;

    public AdaptiveDriverSnapshot(
            String code,
            String title,
            int updatedAt,
            String locale,
            int batchSize,
            int createdAt,
            double ceiling,
            AdaptiveDriverSnapshotStatus status) {
        this.code = code;
        this.title = title;
        this.updatedAt = updatedAt;
        this.locale = locale;
        this.batchSize = batchSize;
        this.createdAt = createdAt;
        this.ceiling = ceiling;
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

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getLocale() {
        return locale;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public AdaptiveDriverSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveDriverSnapshotStatus status) {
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

    public boolean canMoveTo(AdaptiveDriverSnapshotStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == AdaptiveDriverSnapshotStatus.SUSPENDED || next == AdaptiveDriverSnapshotStatus.CLOSED;
            }
            case PENDING -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == AdaptiveDriverSnapshotStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveDriverSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive driver snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "adaptive driver snapshot", code);
    }

    public double adjustedValue() {
        return Math.round(((double) createdAt - (double) batchSize) * 100.0) / 100.0;
    }

    public AdaptiveDriverSnapshot copy() {
        return new AdaptiveDriverSnapshot(code, title, updatedAt, locale, batchSize, createdAt, ceiling, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
