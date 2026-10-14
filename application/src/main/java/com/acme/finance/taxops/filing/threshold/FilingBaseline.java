package com.acme.finance.taxops.filing.threshold;

import com.acme.finance.kit.text.Text;

/** A filing baseline. Its code is unique within a tenant. */
public final class FilingBaseline {
    private final String code;
    private final String title;
    private final double interestRate;
    private final String segment;
    private int revision;
    private final int limit;
    private final String currency;
    private final double amount;
    private FilingBaselineStatus status;

    public FilingBaseline(
            String code,
            String title,
            double interestRate,
            String segment,
            int revision,
            int limit,
            String currency,
            double amount,
            FilingBaselineStatus status) {
        this.code = code;
        this.title = title;
        this.interestRate = interestRate;
        this.segment = segment;
        this.revision = revision;
        this.limit = limit;
        this.currency = currency;
        this.amount = amount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getSegment() {
        return segment;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getLimit() {
        return limit;
    }

    public String getCurrency() {
        return currency;
    }

    public double getAmount() {
        return amount;
    }

    public FilingBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(FilingBaselineStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(FilingBaselineStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == FilingBaselineStatus.APPROVED || next == FilingBaselineStatus.WITHDRAWN;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == FilingBaselineStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(FilingBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double netExposure() {
        return Math.round(((double) revision - (double) limit) * 100.0) / 100.0;
    }

    public FilingBaseline copy() {
        return new FilingBaseline(code, title, interestRate, segment, revision, limit, currency, amount, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
