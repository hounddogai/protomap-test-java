package com.acme.finance.cashmgmt.bankstatement.quota;

import com.acme.finance.kit.text.Text;

/** The record of a regional bank statement review and its current status. */
public final class RegionalBankStatementReview {
    private final String code;
    private final String label;
    private final String locale;
    private final int priority;
    private final String currency;
    private final double weight;
    private RegionalBankStatementReviewStatus status;

    public RegionalBankStatementReview(
            String code,
            String label,
            String locale,
            int priority,
            String currency,
            double weight,
            RegionalBankStatementReviewStatus status) {
        this.code = code;
        this.label = label;
        this.locale = locale;
        this.priority = priority;
        this.currency = currency;
        this.weight = weight;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getLocale() {
        return locale;
    }

    public int getPriority() {
        return priority;
    }

    public String getCurrency() {
        return currency;
    }

    public double getWeight() {
        return weight;
    }

    public RegionalBankStatementReviewStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalBankStatementReviewStatus status) {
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

    public boolean canMoveTo(RegionalBankStatementReviewStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == RegionalBankStatementReviewStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(RegionalBankStatementReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional bank statement review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double effectiveValue() {
        return Math.round((weight - (double) priority) * 100.0) / 100.0;
    }

    public RegionalBankStatementReview copy() {
        return new RegionalBankStatementReview(code, label, locale, priority, currency, weight, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
