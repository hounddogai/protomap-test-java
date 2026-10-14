package com.acme.finance.leasing.amortization.notice;

import com.acme.finance.kit.text.Text;

/** A pending amortization variance. Its code is unique within a tenant. */
public final class PendingAmortizationVariance {
    private final String code;
    private final String title;
    private int startsAt;
    private final int endsAt;
    private final int batchSize;
    private String category;
    private String invoiceRef;
    private final int windowDays;
    private final String fiscalPeriod;
    private final String reviewer;
    private final int retries;
    private PendingAmortizationVarianceStatus status;

    public PendingAmortizationVariance(
            String code,
            String title,
            int startsAt,
            int endsAt,
            int batchSize,
            String category,
            String invoiceRef,
            int windowDays,
            String fiscalPeriod,
            String reviewer,
            int retries,
            PendingAmortizationVarianceStatus status) {
        this.code = code;
        this.title = title;
        this.startsAt = startsAt;
        this.endsAt = endsAt;
        this.batchSize = batchSize;
        this.category = category;
        this.invoiceRef = invoiceRef;
        this.windowDays = windowDays;
        this.fiscalPeriod = fiscalPeriod;
        this.reviewer = reviewer;
        this.retries = retries;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public String getReviewer() {
        return reviewer;
    }

    public int getRetries() {
        return retries;
    }

    public PendingAmortizationVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(PendingAmortizationVarianceStatus status) {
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

    public boolean canMoveTo(PendingAmortizationVarianceStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == PendingAmortizationVarianceStatus.SUSPENDED;
            }
            case ACTIVE -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PendingAmortizationVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending amortization variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double weightedExposure() {
        return Math.round(((double) batchSize + (double) windowDays) * 100.0) / 100.0;
    }

    public PendingAmortizationVariance copy() {
        return new PendingAmortizationVariance(
                code,
                title,
                startsAt,
                endsAt,
                batchSize,
                category,
                invoiceRef,
                windowDays,
                fiscalPeriod,
                reviewer,
                retries,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
