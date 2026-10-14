package com.acme.finance.spendctl.purchasecard.adjustment;

import com.acme.finance.kit.text.Text;

/** A purchase card window as the purchase card team keeps it. */
public final class PurchaseCardWindow {
    private final String code;
    private final String title;
    private int revision;
    private final int priority;
    private final boolean visible;
    private int expiresAt;
    private final double amount;
    private PurchaseCardWindowStatus status;

    public PurchaseCardWindow(
            String code,
            String title,
            int revision,
            int priority,
            boolean visible,
            int expiresAt,
            double amount,
            PurchaseCardWindowStatus status) {
        this.code = code;
        this.title = title;
        this.revision = revision;
        this.priority = priority;
        this.visible = visible;
        this.expiresAt = expiresAt;
        this.amount = amount;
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

    public int getPriority() {
        return priority;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public double getAmount() {
        return amount;
    }

    public PurchaseCardWindowStatus getStatus() {
        return status;
    }

    public void setStatus(PurchaseCardWindowStatus status) {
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

    public boolean canMoveTo(PurchaseCardWindowStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED, IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == PurchaseCardWindowStatus.IN_PROGRESS;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == PurchaseCardWindowStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(PurchaseCardWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("purchase card window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double weightedVolume() {
        return Math.round((amount + (double) revision) * 100.0) / 100.0;
    }

    public PurchaseCardWindow copy() {
        return new PurchaseCardWindow(code, title, revision, priority, visible, expiresAt, amount, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
