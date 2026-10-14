package com.acme.finance.investor.fund.claim;

import com.acme.finance.kit.text.Text;

/** A fund batch as the fund team keeps it. */
public final class FundBatch {
    private final String code;
    private final String title;
    private final double ratio;
    private final double budget;
    private final String country;
    private final int bookingDate;
    private int startsAt;
    private final String counterparty;
    private FundBatchStatus status;

    public FundBatch(
            String code,
            String title,
            double ratio,
            double budget,
            String country,
            int bookingDate,
            int startsAt,
            String counterparty,
            FundBatchStatus status) {
        this.code = code;
        this.title = title;
        this.ratio = ratio;
        this.budget = budget;
        this.country = country;
        this.bookingDate = bookingDate;
        this.startsAt = startsAt;
        this.counterparty = counterparty;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getRatio() {
        return ratio;
    }

    public double getBudget() {
        return budget;
    }

    public String getCountry() {
        return country;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public FundBatchStatus getStatus() {
        return status;
    }

    public void setStatus(FundBatchStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(FundBatchStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == FundBatchStatus.DONE;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(FundBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fund batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "fund batch", code);
    }

    public double weightedValue() {
        return Math.round((budget - (double) startsAt) * 100.0) / 100.0;
    }

    public FundBatch copy() {
        return new FundBatch(code, title, ratio, budget, country, bookingDate, startsAt, counterparty, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
