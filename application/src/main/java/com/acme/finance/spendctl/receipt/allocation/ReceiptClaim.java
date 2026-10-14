package com.acme.finance.spendctl.receipt.allocation;

import com.acme.finance.kit.text.Text;

/** The record of a receipt claim and its current status. */
public final class ReceiptClaim {
    private String code;
    private String title;
    private final String description;
    private final int batchSize;
    private final double score;
    private int expiresAt;
    private ReceiptClaimStatus status;

    public ReceiptClaim(
            String code,
            String title,
            String description,
            int batchSize,
            double score,
            int expiresAt,
            ReceiptClaimStatus status) {
        this.code = code;
        this.title = title;
        this.description = description;
        this.batchSize = batchSize;
        this.score = score;
        this.expiresAt = expiresAt;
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

    public String getDescription() {
        return description;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public double getScore() {
        return score;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public ReceiptClaimStatus getStatus() {
        return status;
    }

    public void setStatus(ReceiptClaimStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ReceiptClaimStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == ReceiptClaimStatus.APPROVED || next == ReceiptClaimStatus.WITHDRAWN;
            }
            case APPROVED -> {
                return next == ReceiptClaimStatus.REJECTED || next == ReceiptClaimStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == ReceiptClaimStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(ReceiptClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("receipt claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double adjustedLoad() {
        return Math.round((double) batchSize * (double) expiresAt * 100.0) / 100.0;
    }

    public ReceiptClaim copy() {
        return new ReceiptClaim(code, title, description, batchSize, score, expiresAt, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
