package com.acme.finance.investor.nav.rule;

import com.acme.finance.kit.text.Text;

/** The record of a tiered nav rule and its current status. */
public final class TieredNavRule {
    private String code;
    private String title;
    private final int bookingDate;
    private int sequence;
    private int durationMinutes;
    private final double cost;
    private final double score;
    private TieredNavRuleStatus status;

    public TieredNavRule(
            String code,
            String title,
            int bookingDate,
            int sequence,
            int durationMinutes,
            double cost,
            double score,
            TieredNavRuleStatus status) {
        this.code = code;
        this.title = title;
        this.bookingDate = bookingDate;
        this.sequence = sequence;
        this.durationMinutes = durationMinutes;
        this.cost = cost;
        this.score = score;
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

    public int getBookingDate() {
        return bookingDate;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public double getCost() {
        return cost;
    }

    public double getScore() {
        return score;
    }

    public TieredNavRuleStatus getStatus() {
        return status;
    }

    public void setStatus(TieredNavRuleStatus status) {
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

    public boolean canMoveTo(TieredNavRuleStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED -> {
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
                return next == TieredNavRuleStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(TieredNavRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered nav rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double weightedExposure() {
        return Math.round(((double) durationMinutes - (double) bookingDate) * 100.0) / 100.0;
    }

    public TieredNavRule copy() {
        return new TieredNavRule(code, title, bookingDate, sequence, durationMinutes, cost, score, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
