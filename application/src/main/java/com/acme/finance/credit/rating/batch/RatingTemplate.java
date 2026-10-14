package com.acme.finance.credit.rating.batch;

import com.acme.finance.kit.text.Text;

/** A rating template. Its code is unique within a tenant. */
public final class RatingTemplate {
    private final String code;
    private String title;
    private final double threshold;
    private final String fiscalPeriod;
    private final int retries;
    private RatingTemplateStatus status;

    public RatingTemplate(
            String code,
            String title,
            double threshold,
            String fiscalPeriod,
            int retries,
            RatingTemplateStatus status) {
        this.code = code;
        this.title = title;
        this.threshold = threshold;
        this.fiscalPeriod = fiscalPeriod;
        this.retries = retries;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public int getRetries() {
        return retries;
    }

    public RatingTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(RatingTemplateStatus status) {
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

    public boolean canMoveTo(RatingTemplateStatus next) {
        switch (status) {
            case CREATED -> {
                return next == RatingTemplateStatus.VALIDATED || next == RatingTemplateStatus.RETIRED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(RatingTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rating template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double weightedTotal() {
        return Math.round(((double) retries + threshold) * 100.0) / 100.0;
    }

    public RatingTemplate copy() {
        return new RatingTemplate(code, title, threshold, fiscalPeriod, retries, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
