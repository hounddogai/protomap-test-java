package com.acme.finance.spendctl.purchasecard.snapshot;

import com.acme.finance.kit.text.Text;

/** A purchase card draft as the purchase card team keeps it. */
public final class PurchaseCardDraft {
    private final String code;
    private final String label;
    private final int attempts;
    private final String channel;
    private final double weight;
    private final int valueDate;
    private int createdAt;
    private PurchaseCardDraftStatus status;

    public PurchaseCardDraft(
            String code,
            String label,
            int attempts,
            String channel,
            double weight,
            int valueDate,
            int createdAt,
            PurchaseCardDraftStatus status) {
        this.code = code;
        this.label = label;
        this.attempts = attempts;
        this.channel = channel;
        this.weight = weight;
        this.valueDate = valueDate;
        this.createdAt = createdAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getChannel() {
        return channel;
    }

    public double getWeight() {
        return weight;
    }

    public int getValueDate() {
        return valueDate;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public PurchaseCardDraftStatus getStatus() {
        return status;
    }

    public void setStatus(PurchaseCardDraftStatus status) {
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

    public boolean canMoveTo(PurchaseCardDraftStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == PurchaseCardDraftStatus.READY || next == PurchaseCardDraftStatus.DRAINING;
            }
            case READY -> {
                return next == PurchaseCardDraftStatus.DRAINING || next == PurchaseCardDraftStatus.STOPPED;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PurchaseCardDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("purchase card draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double adjustedValue() {
        return Math.round(((double) valueDate + (double) attempts) * 100.0) / 100.0;
    }

    public PurchaseCardDraft copy() {
        return new PurchaseCardDraft(code, label, attempts, channel, weight, valueDate, createdAt, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
