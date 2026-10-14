package com.acme.finance.regreport.submission.window;

import com.acme.finance.kit.text.Text;

/** One submission window, with what the planners need to act on it. */
public final class SubmissionWindow {
    private final String code;
    private final String name;
    private final String region;
    private final String currency;
    private final double weight;
    private final double floorValue;
    private final double interestRate;
    private final int limit;
    private SubmissionWindowStatus status;

    public SubmissionWindow(
            String code,
            String name,
            String region,
            String currency,
            double weight,
            double floorValue,
            double interestRate,
            int limit,
            SubmissionWindowStatus status) {
        this.code = code;
        this.name = name;
        this.region = region;
        this.currency = currency;
        this.weight = weight;
        this.floorValue = floorValue;
        this.interestRate = interestRate;
        this.limit = limit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getRegion() {
        return region;
    }

    public String getCurrency() {
        return currency;
    }

    public double getWeight() {
        return weight;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getLimit() {
        return limit;
    }

    public SubmissionWindowStatus getStatus() {
        return status;
    }

    public void setStatus(SubmissionWindowStatus status) {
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

    public boolean canMoveTo(SubmissionWindowStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == SubmissionWindowStatus.SUSPENDED || next == SubmissionWindowStatus.CLOSED;
            }
            case PENDING -> {
                return next == SubmissionWindowStatus.CLOSED;
            }
            case ACTIVE -> {
                return next == SubmissionWindowStatus.SUSPENDED || next == SubmissionWindowStatus.CLOSED;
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

    public void moveTo(SubmissionWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("submission window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double netTotal() {
        return Math.round(((double) limit + interestRate) * 100.0) / 100.0;
    }

    public SubmissionWindow copy() {
        return new SubmissionWindow(code, name, region, currency, weight, floorValue, interestRate, limit, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
