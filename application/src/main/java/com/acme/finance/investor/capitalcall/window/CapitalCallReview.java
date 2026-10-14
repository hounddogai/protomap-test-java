package com.acme.finance.investor.capitalcall.window;

import com.acme.finance.kit.text.Text;

/** A capital call review as the capital call team keeps it. */
public final class CapitalCallReview {
    private String code;
    private String title;
    private String ownerId;
    private int expiresAt;
    private final int quantity;
    private int tenorDays;
    private final String entityCode;
    private final String category;
    private final double interestRate;
    private final int endsAt;
    private CapitalCallReviewStatus status;

    public CapitalCallReview(
            String code,
            String title,
            String ownerId,
            int expiresAt,
            int quantity,
            int tenorDays,
            String entityCode,
            String category,
            double interestRate,
            int endsAt,
            CapitalCallReviewStatus status) {
        this.code = code;
        this.title = title;
        this.ownerId = ownerId;
        this.expiresAt = expiresAt;
        this.quantity = quantity;
        this.tenorDays = tenorDays;
        this.entityCode = entityCode;
        this.category = category;
        this.interestRate = interestRate;
        this.endsAt = endsAt;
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

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getCategory() {
        return category;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public CapitalCallReviewStatus getStatus() {
        return status;
    }

    public void setStatus(CapitalCallReviewStatus status) {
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

    public boolean canMoveTo(CapitalCallReviewStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(CapitalCallReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capital call review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "capital call review", code);
    }

    public double effectiveExposure() {
        return Math.round((double) expiresAt * (double) endsAt * 100.0) / 100.0;
    }

    public CapitalCallReview copy() {
        return new CapitalCallReview(
                code,
                title,
                ownerId,
                expiresAt,
                quantity,
                tenorDays,
                entityCode,
                category,
                interestRate,
                endsAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
