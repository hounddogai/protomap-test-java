package com.acme.finance.investor.commitment.forecast;

import com.acme.finance.kit.text.Text;

/** One commitment summary, with what the planners need to act on it. */
public final class CommitmentSummary {
    private final String code;
    private final String title;
    private final double minimum;
    private final double margin;
    private String locale;
    private final double taxRate;
    private String entityCode;
    private CommitmentSummaryStatus status;

    public CommitmentSummary(
            String code,
            String title,
            double minimum,
            double margin,
            String locale,
            double taxRate,
            String entityCode,
            CommitmentSummaryStatus status) {
        this.code = code;
        this.title = title;
        this.minimum = minimum;
        this.margin = margin;
        this.locale = locale;
        this.taxRate = taxRate;
        this.entityCode = entityCode;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getMinimum() {
        return minimum;
    }

    public double getMargin() {
        return margin;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public CommitmentSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(CommitmentSummaryStatus status) {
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

    public boolean canMoveTo(CommitmentSummaryStatus next) {
        switch (status) {
            case CREATED -> {
                return next == CommitmentSummaryStatus.VALIDATED || next == CommitmentSummaryStatus.RETIRED;
            }
            case VALIDATED -> {
                switch (next) {
                    case RETIRED -> {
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

    public void moveTo(CommitmentSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("commitment summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double weightedExposure() {
        return Math.round((margin - taxRate) * 100.0) / 100.0;
    }

    public CommitmentSummary copy() {
        return new CommitmentSummary(code, title, minimum, margin, locale, taxRate, entityCode, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
