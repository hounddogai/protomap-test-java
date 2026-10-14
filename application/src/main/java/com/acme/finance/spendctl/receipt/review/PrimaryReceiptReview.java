package com.acme.finance.spendctl.receipt.review;

import com.acme.finance.kit.text.Text;

/** A primary receipt review as the receipt team keeps it. */
public final class PrimaryReceiptReview {
    private String code;
    private String label;
    private String checksum;
    private String title;
    private int createdAt;
    private final String externalRef;
    private PrimaryReceiptReviewStatus status;

    public PrimaryReceiptReview(
            String code,
            String label,
            String checksum,
            String title,
            int createdAt,
            String externalRef,
            PrimaryReceiptReviewStatus status) {
        this.code = code;
        this.label = label;
        this.checksum = checksum;
        this.title = title;
        this.createdAt = createdAt;
        this.externalRef = externalRef;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public PrimaryReceiptReviewStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryReceiptReviewStatus status) {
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

    public boolean canMoveTo(PrimaryReceiptReviewStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == PrimaryReceiptReviewStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(PrimaryReceiptReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary receipt review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "primary receipt review", code);
    }

    public double measuredValue() {
        return (double) createdAt;
    }

    public PrimaryReceiptReview copy() {
        return new PrimaryReceiptReview(code, label, checksum, title, createdAt, externalRef, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
