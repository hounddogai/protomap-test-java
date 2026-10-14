package com.acme.finance.spendctl.receipt.notice;

import com.acme.finance.kit.text.Text;

/** The record of a adaptive receipt notice and its current status. */
public final class AdaptiveReceiptNotice {
    private String code;
    private final String name;
    private String notes;
    private int createdAt;
    private final double amount;
    private final double ratio;
    private AdaptiveReceiptNoticeStatus status;

    public AdaptiveReceiptNotice(
            String code,
            String name,
            String notes,
            int createdAt,
            double amount,
            double ratio,
            AdaptiveReceiptNoticeStatus status) {
        this.code = code;
        this.name = name;
        this.notes = notes;
        this.createdAt = createdAt;
        this.amount = amount;
        this.ratio = ratio;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getAmount() {
        return amount;
    }

    public double getRatio() {
        return ratio;
    }

    public AdaptiveReceiptNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveReceiptNoticeStatus status) {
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

    public boolean canMoveTo(AdaptiveReceiptNoticeStatus next) {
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
                return next == AdaptiveReceiptNoticeStatus.REVOKED || next == AdaptiveReceiptNoticeStatus.EXPIRED;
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

    public void moveTo(AdaptiveReceiptNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive receipt notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double adjustedVolume() {
        return Math.round((double) createdAt * ratio * 100.0) / 100.0;
    }

    public AdaptiveReceiptNotice copy() {
        return new AdaptiveReceiptNotice(code, name, notes, createdAt, amount, ratio, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
