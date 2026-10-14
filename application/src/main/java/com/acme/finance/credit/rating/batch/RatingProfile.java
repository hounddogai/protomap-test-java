package com.acme.finance.credit.rating.batch;

import com.acme.finance.kit.text.Text;

/** A rating profile as the rating team keeps it. */
public final class RatingProfile {
    private String code;
    private String title;
    private final String ledgerCode;
    private final boolean visible;
    private final double budget;
    private String region;
    private double interestRate;
    private int updatedAt;
    private final double exposure;
    private RatingProfileStatus status;

    public RatingProfile(
            String code,
            String title,
            String ledgerCode,
            boolean visible,
            double budget,
            String region,
            double interestRate,
            int updatedAt,
            double exposure,
            RatingProfileStatus status) {
        this.code = code;
        this.title = title;
        this.ledgerCode = ledgerCode;
        this.visible = visible;
        this.budget = budget;
        this.region = region;
        this.interestRate = interestRate;
        this.updatedAt = updatedAt;
        this.exposure = exposure;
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

    public String getLedgerCode() {
        return ledgerCode;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getBudget() {
        return budget;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public double getExposure() {
        return exposure;
    }

    public RatingProfileStatus getStatus() {
        return status;
    }

    public void setStatus(RatingProfileStatus status) {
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

    public boolean canMoveTo(RatingProfileStatus next) {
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
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == RatingProfileStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(RatingProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rating profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double effectiveValue() {
        return Math.round(interestRate * budget * 100.0) / 100.0;
    }

    public RatingProfile copy() {
        return new RatingProfile(
                code,
                title,
                ledgerCode,
                visible,
                budget,
                region,
                interestRate,
                updatedAt,
                exposure,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
