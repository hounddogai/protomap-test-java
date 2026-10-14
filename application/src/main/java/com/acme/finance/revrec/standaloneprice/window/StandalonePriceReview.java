package com.acme.finance.revrec.standaloneprice.window;

import com.acme.finance.kit.text.Text;

/** One standalone price review, with what the planners need to act on it. */
public final class StandalonePriceReview {
    private String code;
    private String label;
    private String phone;
    private String region;
    private final double amount;
    private final double principal;
    private final boolean approved;
    private final double taxRate;
    private final String reviewer;
    private StandalonePriceReviewStatus status;

    public StandalonePriceReview(
            String code,
            String label,
            String phone,
            String region,
            double amount,
            double principal,
            boolean approved,
            double taxRate,
            String reviewer,
            StandalonePriceReviewStatus status) {
        this.code = code;
        this.label = label;
        this.phone = phone;
        this.region = region;
        this.amount = amount;
        this.principal = principal;
        this.approved = approved;
        this.taxRate = taxRate;
        this.reviewer = reviewer;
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

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public double getAmount() {
        return amount;
    }

    public double getPrincipal() {
        return principal;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getReviewer() {
        return reviewer;
    }

    public StandalonePriceReviewStatus getStatus() {
        return status;
    }

    public void setStatus(StandalonePriceReviewStatus status) {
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

    public boolean canMoveTo(StandalonePriceReviewStatus next) {
        switch (status) {
            case OPEN -> {
                return next == StandalonePriceReviewStatus.IN_REVIEW || next == StandalonePriceReviewStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(StandalonePriceReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("standalone price review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double netExposure() {
        return Math.round((taxRate - amount) * 100.0) / 100.0;
    }

    public StandalonePriceReview copy() {
        return new StandalonePriceReview(
                code,
                label,
                phone,
                region,
                amount,
                principal,
                approved,
                taxRate,
                reviewer,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
