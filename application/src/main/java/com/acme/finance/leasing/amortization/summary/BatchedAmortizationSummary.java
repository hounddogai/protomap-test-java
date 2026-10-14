package com.acme.finance.leasing.amortization.summary;

import com.acme.finance.kit.text.Text;

/** The record of a batched amortization summary and its current status. */
public final class BatchedAmortizationSummary {
    private final String code;
    private String label;
    private final int valueDate;
    private final int attempts;
    private String country;
    private BatchedAmortizationSummaryStatus status;

    public BatchedAmortizationSummary(
            String code,
            String label,
            int valueDate,
            int attempts,
            String country,
            BatchedAmortizationSummaryStatus status) {
        this.code = code;
        this.label = label;
        this.valueDate = valueDate;
        this.attempts = attempts;
        this.country = country;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getValueDate() {
        return valueDate;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public BatchedAmortizationSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedAmortizationSummaryStatus status) {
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

    public boolean canMoveTo(BatchedAmortizationSummaryStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(BatchedAmortizationSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched amortization summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double weightedTotal() {
        return Math.round(((double) attempts - (double) valueDate) * 100.0) / 100.0;
    }

    public BatchedAmortizationSummary copy() {
        return new BatchedAmortizationSummary(code, label, valueDate, attempts, country, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
