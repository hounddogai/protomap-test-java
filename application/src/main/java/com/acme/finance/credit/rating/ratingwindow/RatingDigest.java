package com.acme.finance.credit.rating.ratingwindow;

import com.acme.finance.kit.text.Text;

/** One rating digest, with what the planners need to act on it. */
public final class RatingDigest {
    private String code;
    private String title;
    private String fiscalPeriod;
    private double approvalLimit;
    private final boolean archived;
    private final String notes;
    private final String currency;
    private final String externalRef;
    private final String phone;
    private final int durationMinutes;
    private final int capacity;
    private RatingDigestStatus status;

    public RatingDigest(
            String code,
            String title,
            String fiscalPeriod,
            double approvalLimit,
            boolean archived,
            String notes,
            String currency,
            String externalRef,
            String phone,
            int durationMinutes,
            int capacity,
            RatingDigestStatus status) {
        this.code = code;
        this.title = title;
        this.fiscalPeriod = fiscalPeriod;
        this.approvalLimit = approvalLimit;
        this.archived = archived;
        this.notes = notes;
        this.currency = currency;
        this.externalRef = externalRef;
        this.phone = phone;
        this.durationMinutes = durationMinutes;
        this.capacity = capacity;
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

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public void setApprovalLimit(double approvalLimit) {
        this.approvalLimit = approvalLimit;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getNotes() {
        return notes;
    }

    public String getCurrency() {
        return currency;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public String getPhone() {
        return phone;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public int getCapacity() {
        return capacity;
    }

    public RatingDigestStatus getStatus() {
        return status;
    }

    public void setStatus(RatingDigestStatus status) {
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

    public boolean canMoveTo(RatingDigestStatus next) {
        switch (status) {
            case IDLE -> {
                return next == RatingDigestStatus.DRAINING;
            }
            case WARMING -> {
                return next == RatingDigestStatus.DRAINING;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == RatingDigestStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(RatingDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rating digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "rating digest", code);
    }

    public double projectedVolume() {
        return Math.round(approvalLimit * (double) capacity * 100.0) / 100.0;
    }

    public RatingDigest copy() {
        return new RatingDigest(
                code,
                title,
                fiscalPeriod,
                approvalLimit,
                archived,
                notes,
                currency,
                externalRef,
                phone,
                durationMinutes,
                capacity,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
