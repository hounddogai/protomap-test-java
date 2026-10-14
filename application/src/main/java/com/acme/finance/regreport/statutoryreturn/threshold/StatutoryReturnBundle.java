package com.acme.finance.regreport.statutoryreturn.threshold;

import com.acme.finance.kit.text.Text;

/** The record of a statutory return bundle and its current status. */
public final class StatutoryReturnBundle {
    private final String code;
    private final String title;
    private int revision;
    private final int quantity;
    private int endsAt;
    private final int retries;
    private StatutoryReturnBundleStatus status;

    public StatutoryReturnBundle(
            String code,
            String title,
            int revision,
            int quantity,
            int endsAt,
            int retries,
            StatutoryReturnBundleStatus status) {
        this.code = code;
        this.title = title;
        this.revision = revision;
        this.quantity = quantity;
        this.endsAt = endsAt;
        this.retries = retries;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public int getRetries() {
        return retries;
    }

    public StatutoryReturnBundleStatus getStatus() {
        return status;
    }

    public void setStatus(StatutoryReturnBundleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(StatutoryReturnBundleStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == StatutoryReturnBundleStatus.COMPLETED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == StatutoryReturnBundleStatus.COMPLETED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(StatutoryReturnBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("statutory return bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "statutory return bundle", code);
    }

    public double weightedLoad() {
        return Math.round(((double) retries + (double) quantity) * 100.0) / 100.0;
    }

    public StatutoryReturnBundle copy() {
        return new StatutoryReturnBundle(code, title, revision, quantity, endsAt, retries, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
