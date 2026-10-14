package com.acme.finance.regreport.filing.filingsummary;

import com.acme.finance.kit.text.Text;

/** One weighted filing summary, with what the planners need to act on it. */
public final class WeightedFilingSummary {
    private final String code;
    private final String title;
    private final String externalRef;
    private final String country;
    private final int quantity;
    private WeightedFilingSummaryStatus status;

    public WeightedFilingSummary(
            String code,
            String title,
            String externalRef,
            String country,
            int quantity,
            WeightedFilingSummaryStatus status) {
        this.code = code;
        this.title = title;
        this.externalRef = externalRef;
        this.country = country;
        this.quantity = quantity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public String getCountry() {
        return country;
    }

    public int getQuantity() {
        return quantity;
    }

    public WeightedFilingSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedFilingSummaryStatus status) {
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

    public boolean canMoveTo(WeightedFilingSummaryStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == WeightedFilingSummaryStatus.RESOLVED || next == WeightedFilingSummaryStatus.REOPENED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED -> {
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

    public void moveTo(WeightedFilingSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted filing summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double measuredValue() {
        return (double) quantity;
    }

    public WeightedFilingSummary copy() {
        return new WeightedFilingSummary(code, title, externalRef, country, quantity, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
