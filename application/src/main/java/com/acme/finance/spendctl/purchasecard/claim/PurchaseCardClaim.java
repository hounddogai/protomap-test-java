package com.acme.finance.spendctl.purchasecard.claim;

import com.acme.finance.kit.text.Text;

/** One purchase card claim, with what the planners need to act on it. */
public final class PurchaseCardClaim {
    private final String code;
    private final String title;
    private final double margin;
    private final double fxRate;
    private int createdAt;
    private final int quantity;
    private PurchaseCardClaimStatus status;

    public PurchaseCardClaim(
            String code,
            String title,
            double margin,
            double fxRate,
            int createdAt,
            int quantity,
            PurchaseCardClaimStatus status) {
        this.code = code;
        this.title = title;
        this.margin = margin;
        this.fxRate = fxRate;
        this.createdAt = createdAt;
        this.quantity = quantity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getMargin() {
        return margin;
    }

    public double getFxRate() {
        return fxRate;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getQuantity() {
        return quantity;
    }

    public PurchaseCardClaimStatus getStatus() {
        return status;
    }

    public void setStatus(PurchaseCardClaimStatus status) {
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

    public boolean canMoveTo(PurchaseCardClaimStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == PurchaseCardClaimStatus.ARCHIVED;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PurchaseCardClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("purchase card claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "purchase card claim", code);
    }

    public double netLoad() {
        return Math.round(fxRate * (double) quantity * 100.0) / 100.0;
    }

    public PurchaseCardClaim copy() {
        return new PurchaseCardClaim(code, title, margin, fxRate, createdAt, quantity, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
