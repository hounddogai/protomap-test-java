package com.acme.finance.spendctl.purchasecard.review;

import com.acme.finance.kit.text.Text;

/** A purchase card review. Its code is unique within a tenant. */
public final class PurchaseCardReview {
    private String code;
    private String name;
    private String ledgerCode;
    private final double amount;
    private int updatedAt;
    private final String checksum;
    private double ceiling;
    private final String ownerId;
    private PurchaseCardReviewStatus status;

    public PurchaseCardReview(
            String code,
            String name,
            String ledgerCode,
            double amount,
            int updatedAt,
            String checksum,
            double ceiling,
            String ownerId,
            PurchaseCardReviewStatus status) {
        this.code = code;
        this.name = name;
        this.ledgerCode = ledgerCode;
        this.amount = amount;
        this.updatedAt = updatedAt;
        this.checksum = checksum;
        this.ceiling = ceiling;
        this.ownerId = ownerId;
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

    public void setName(String name) {
        this.name = name;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public double getAmount() {
        return amount;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getChecksum() {
        return checksum;
    }

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public PurchaseCardReviewStatus getStatus() {
        return status;
    }

    public void setStatus(PurchaseCardReviewStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PurchaseCardReviewStatus next) {
        switch (status) {
            case NEW -> {
                return next == PurchaseCardReviewStatus.RUNNING || next == PurchaseCardReviewStatus.FAILED;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == PurchaseCardReviewStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(PurchaseCardReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("purchase card review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double effectiveExposure() {
        return Math.round((ceiling - (double) updatedAt) * 100.0) / 100.0;
    }

    public PurchaseCardReview copy() {
        return new PurchaseCardReview(code, name, ledgerCode, amount, updatedAt, checksum, ceiling, ownerId, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
