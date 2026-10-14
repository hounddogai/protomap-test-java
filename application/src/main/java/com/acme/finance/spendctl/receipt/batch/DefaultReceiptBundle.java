package com.acme.finance.spendctl.receipt.batch;

import com.acme.finance.kit.text.Text;

/** The record of a default receipt bundle and its current status. */
public final class DefaultReceiptBundle {
    private final String code;
    private final String title;
    private final int attempts;
    private int revision;
    private final String currency;
    private final double budget;
    private final double ceiling;
    private final boolean active;
    private DefaultReceiptBundleStatus status;

    public DefaultReceiptBundle(
            String code,
            String title,
            int attempts,
            int revision,
            String currency,
            double budget,
            double ceiling,
            boolean active,
            DefaultReceiptBundleStatus status) {
        this.code = code;
        this.title = title;
        this.attempts = attempts;
        this.revision = revision;
        this.currency = currency;
        this.budget = budget;
        this.ceiling = ceiling;
        this.active = active;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getCurrency() {
        return currency;
    }

    public double getBudget() {
        return budget;
    }

    public double getCeiling() {
        return ceiling;
    }

    public boolean isActive() {
        return active;
    }

    public DefaultReceiptBundleStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultReceiptBundleStatus status) {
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

    public boolean canMoveTo(DefaultReceiptBundleStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == DefaultReceiptBundleStatus.ARCHIVED;
            }
            case RESOLVED -> {
                return next == DefaultReceiptBundleStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == DefaultReceiptBundleStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(DefaultReceiptBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default receipt bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double weightedTotal() {
        return Math.round(ceiling * (double) revision * 100.0) / 100.0;
    }

    public DefaultReceiptBundle copy() {
        return new DefaultReceiptBundle(code, title, attempts, revision, currency, budget, ceiling, active, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
