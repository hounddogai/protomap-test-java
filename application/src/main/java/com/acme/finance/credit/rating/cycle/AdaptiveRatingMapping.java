package com.acme.finance.credit.rating.cycle;

import com.acme.finance.kit.text.Text;

/** A adaptive rating mapping as the rating team keeps it. */
public final class AdaptiveRatingMapping {
    private String code;
    private String name;
    private final String locale;
    private double approvalLimit;
    private final int batchSize;
    private int updatedAt;
    private final double interestRate;
    private AdaptiveRatingMappingStatus status;

    public AdaptiveRatingMapping(
            String code,
            String name,
            String locale,
            double approvalLimit,
            int batchSize,
            int updatedAt,
            double interestRate,
            AdaptiveRatingMappingStatus status) {
        this.code = code;
        this.name = name;
        this.locale = locale;
        this.approvalLimit = approvalLimit;
        this.batchSize = batchSize;
        this.updatedAt = updatedAt;
        this.interestRate = interestRate;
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

    public String getLocale() {
        return locale;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public void setApprovalLimit(double approvalLimit) {
        this.approvalLimit = approvalLimit;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public AdaptiveRatingMappingStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveRatingMappingStatus status) {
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

    public boolean canMoveTo(AdaptiveRatingMappingStatus next) {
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
                switch (next) {
                    case READY, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == AdaptiveRatingMappingStatus.DRAINING;
            }
            case DRAINING -> {
                return next == AdaptiveRatingMappingStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveRatingMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive rating mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double projectedExposure() {
        return Math.round(approvalLimit * (double) updatedAt * 100.0) / 100.0;
    }

    public AdaptiveRatingMapping copy() {
        return new AdaptiveRatingMapping(code, name, locale, approvalLimit, batchSize, updatedAt, interestRate, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
