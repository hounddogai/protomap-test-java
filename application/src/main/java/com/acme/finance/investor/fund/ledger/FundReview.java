package com.acme.finance.investor.fund.ledger;

import com.acme.finance.kit.text.Text;

/** One fund review, with what the planners need to act on it. */
public final class FundReview {
    private String code;
    private final String name;
    private final String contactEmail;
    private String notes;
    private final String fiscalPeriod;
    private final String externalRef;
    private int batchSize;
    private final String summary;
    private final String source;
    private int expiresAt;
    private FundReviewStatus status;

    public FundReview(
            String code,
            String name,
            String contactEmail,
            String notes,
            String fiscalPeriod,
            String externalRef,
            int batchSize,
            String summary,
            String source,
            int expiresAt,
            FundReviewStatus status) {
        this.code = code;
        this.name = name;
        this.contactEmail = contactEmail;
        this.notes = notes;
        this.fiscalPeriod = fiscalPeriod;
        this.externalRef = externalRef;
        this.batchSize = batchSize;
        this.summary = summary;
        this.source = source;
        this.expiresAt = expiresAt;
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

    public String getContactEmail() {
        return contactEmail;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public String getSummary() {
        return summary;
    }

    public String getSource() {
        return source;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public FundReviewStatus getStatus() {
        return status;
    }

    public void setStatus(FundReviewStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(FundReviewStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == FundReviewStatus.PENDING || next == FundReviewStatus.SUSPENDED;
            }
            case PENDING -> {
                return next == FundReviewStatus.ACTIVE || next == FundReviewStatus.SUSPENDED;
            }
            case ACTIVE -> {
                return next == FundReviewStatus.SUSPENDED;
            }
            case SUSPENDED -> {
                return next == FundReviewStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(FundReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fund review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double netLoad() {
        return Math.round(((double) expiresAt + (double) batchSize) * 100.0) / 100.0;
    }

    public FundReview copy() {
        return new FundReview(
                code,
                name,
                contactEmail,
                notes,
                fiscalPeriod,
                externalRef,
                batchSize,
                summary,
                source,
                expiresAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
