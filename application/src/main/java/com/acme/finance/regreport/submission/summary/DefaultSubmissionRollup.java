package com.acme.finance.regreport.submission.summary;

import com.acme.finance.kit.text.Text;

/** One default submission rollup, with what the planners need to act on it. */
public final class DefaultSubmissionRollup {
    private String code;
    private String label;
    private String counterparty;
    private final int durationMinutes;
    private double margin;
    private double interestRate;
    private int startsAt;
    private final double floorValue;
    private DefaultSubmissionRollupStatus status;

    public DefaultSubmissionRollup(
            String code,
            String label,
            String counterparty,
            int durationMinutes,
            double margin,
            double interestRate,
            int startsAt,
            double floorValue,
            DefaultSubmissionRollupStatus status) {
        this.code = code;
        this.label = label;
        this.counterparty = counterparty;
        this.durationMinutes = durationMinutes;
        this.margin = margin;
        this.interestRate = interestRate;
        this.startsAt = startsAt;
        this.floorValue = floorValue;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public DefaultSubmissionRollupStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultSubmissionRollupStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(DefaultSubmissionRollupStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case READY -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(DefaultSubmissionRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default submission rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double projectedTotal() {
        return Math.round((interestRate + floorValue) * 100.0) / 100.0;
    }

    public DefaultSubmissionRollup copy() {
        return new DefaultSubmissionRollup(
                code,
                label,
                counterparty,
                durationMinutes,
                margin,
                interestRate,
                startsAt,
                floorValue,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
