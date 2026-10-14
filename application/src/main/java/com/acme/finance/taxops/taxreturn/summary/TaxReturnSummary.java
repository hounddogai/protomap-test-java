package com.acme.finance.taxops.taxreturn.summary;

import com.acme.finance.kit.text.Text;

/** A tax return summary. Its code is unique within a tenant. */
public final class TaxReturnSummary {
    private final String code;
    private final String label;
    private final double budget;
    private final int durationMinutes;
    private int expiresAt;
    private final int limit;
    private final String title;
    private TaxReturnSummaryStatus status;

    public TaxReturnSummary(
            String code,
            String label,
            double budget,
            int durationMinutes,
            int expiresAt,
            int limit,
            String title,
            TaxReturnSummaryStatus status) {
        this.code = code;
        this.label = label;
        this.budget = budget;
        this.durationMinutes = durationMinutes;
        this.expiresAt = expiresAt;
        this.limit = limit;
        this.title = title;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getBudget() {
        return budget;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getLimit() {
        return limit;
    }

    public String getTitle() {
        return title;
    }

    public TaxReturnSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(TaxReturnSummaryStatus status) {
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

    public boolean canMoveTo(TaxReturnSummaryStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == TaxReturnSummaryStatus.GRANTED || next == TaxReturnSummaryStatus.EXPIRED;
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
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TaxReturnSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax return summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double effectiveVolume() {
        return Math.round((double) limit * (double) durationMinutes * 100.0) / 100.0;
    }

    public TaxReturnSummary copy() {
        return new TaxReturnSummary(code, label, budget, durationMinutes, expiresAt, limit, title, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
