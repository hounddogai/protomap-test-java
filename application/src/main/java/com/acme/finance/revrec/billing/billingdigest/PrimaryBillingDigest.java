package com.acme.finance.revrec.billing.billingdigest;

import com.acme.finance.kit.text.Text;

/** A primary billing digest as the billing team keeps it. */
public final class PrimaryBillingDigest {
    private String code;
    private String title;
    private final int windowDays;
    private final int batchSize;
    private final int valueDate;
    private double score;
    private final int retries;
    private final int capacity;
    private PrimaryBillingDigestStatus status;

    public PrimaryBillingDigest(
            String code,
            String title,
            int windowDays,
            int batchSize,
            int valueDate,
            double score,
            int retries,
            int capacity,
            PrimaryBillingDigestStatus status) {
        this.code = code;
        this.title = title;
        this.windowDays = windowDays;
        this.batchSize = batchSize;
        this.valueDate = valueDate;
        this.score = score;
        this.retries = retries;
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

    public int getWindowDays() {
        return windowDays;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public int getValueDate() {
        return valueDate;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public int getRetries() {
        return retries;
    }

    public int getCapacity() {
        return capacity;
    }

    public PrimaryBillingDigestStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryBillingDigestStatus status) {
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

    public boolean canMoveTo(PrimaryBillingDigestStatus next) {
        switch (status) {
            case OPEN -> {
                return next == PrimaryBillingDigestStatus.IN_REVIEW;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case ARCHIVED -> {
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

    public void moveTo(PrimaryBillingDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary billing digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double netVolume() {
        return Math.round((double) capacity * (double) batchSize * 100.0) / 100.0;
    }

    public PrimaryBillingDigest copy() {
        return new PrimaryBillingDigest(
                code,
                title,
                windowDays,
                batchSize,
                valueDate,
                score,
                retries,
                capacity,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
