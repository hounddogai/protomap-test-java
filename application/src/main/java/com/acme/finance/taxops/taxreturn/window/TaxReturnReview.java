package com.acme.finance.taxops.taxreturn.window;

import com.acme.finance.kit.text.Text;

/** A tax return review. Its code is unique within a tenant. */
public final class TaxReturnReview {
    private String code;
    private String name;
    private double interestRate;
    private final String unit;
    private final boolean active;
    private int createdAt;
    private final int limit;
    private final String externalRef;
    private final String ownerId;
    private final String title;
    private TaxReturnReviewStatus status;

    public TaxReturnReview(
            String code,
            String name,
            double interestRate,
            String unit,
            boolean active,
            int createdAt,
            int limit,
            String externalRef,
            String ownerId,
            String title,
            TaxReturnReviewStatus status) {
        this.code = code;
        this.name = name;
        this.interestRate = interestRate;
        this.unit = unit;
        this.active = active;
        this.createdAt = createdAt;
        this.limit = limit;
        this.externalRef = externalRef;
        this.ownerId = ownerId;
        this.title = title;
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

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public String getUnit() {
        return unit;
    }

    public boolean isActive() {
        return active;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getLimit() {
        return limit;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getTitle() {
        return title;
    }

    public TaxReturnReviewStatus getStatus() {
        return status;
    }

    public void setStatus(TaxReturnReviewStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TaxReturnReviewStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == TaxReturnReviewStatus.PUBLISHED || next == TaxReturnReviewStatus.RETIRED;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TaxReturnReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax return review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double effectiveLoad() {
        return Math.round((interestRate + (double) limit) * 100.0) / 100.0;
    }

    public TaxReturnReview copy() {
        return new TaxReturnReview(
                code,
                name,
                interestRate,
                unit,
                active,
                createdAt,
                limit,
                externalRef,
                ownerId,
                title,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
